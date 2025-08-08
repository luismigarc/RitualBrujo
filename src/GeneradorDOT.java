import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class GeneradorDOT {

    // Método principal que exporta el grafo en formato DOT para GraphViz
    public static void exportar(Grafo grafo, Resultado dijkstra, Resultado bellman, String ruta) {
        try (FileWriter writer = new FileWriter(ruta)) {
            writer.write("digraph G {\n"); // Inicio del grafo dirigido

            // Crear los nodos con etiqueta "Aldea #" y víctimas
            for (int i = 0; i < grafo.n; i++) {
                writer.write(String.format("  %d [label=\"Aldea %d\\nV: %d\"];\n", i, i, grafo.victimas[i]));
            }

            // Crear las aristas (caminos) entre aldeas
            for (int u = 0; u < grafo.n; u++) {
                for (Arista arista : grafo.vecinos(u)) {
                    // Determina si esta arista está en el camino de Dijkstra o Bellman-Ford
                    String estilo = obtenerEstilo(u, arista.destino, dijkstra.camino, bellman.camino);
                    // Escribe la arista en el archivo DOT con el peso como etiqueta
                    writer.write(String.format("  %d -> %d [label=\"%d\"%s];\n", u, arista.destino, arista.peso, estilo));
                }
            }

            writer.write("}\n"); // Cierra el bloque del grafo
            System.out.println("Archivo DOT generado: " + ruta);
        } catch (IOException e) {
            e.printStackTrace(); // Si hay error al escribir, lo imprime
        }
    }

    //  Método auxiliar para determinar el estilo de una arista según el camino
    private static String obtenerEstilo(int u, int v, List<Integer> caminoD, List<Integer> caminoB) {
        boolean enDijkstra = contieneArco(caminoD, u, v);   // ¿Está en el camino más corto?
        boolean enBellman = contieneArco(caminoB, u, v);    // ¿Está en el camino con más víctimas?

        // Decide el color y grosor según qué caminos la usan
        if (enDijkstra && enBellman) return ", color=\"gold\", penwidth=3";  // Ambos = Dorado
        if (enDijkstra) return ", color=\"blue\", penwidth=3";               // Solo Dijkstra = Azul
        if (enBellman) return ", color=\"red\", penwidth=3";                 // Solo Bellman-Ford = Rojo
        return ""; // Sin estilo especial
    }

    // Verifica si un arco (u → v) aparece en una lista de nodos (camino)
    private static boolean contieneArco(List<Integer> camino, int u, int v) {
        for (int i = 0; i < camino.size() - 1; i++) {
            if (camino.get(i) == u && camino.get(i + 1) == v) return true;
        }
        return false;
    }
}
