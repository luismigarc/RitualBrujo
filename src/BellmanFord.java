import java.util.*;

public class BellmanFord {

    // Encuentra el camino desde 'origen' hasta 'destino' con el mayor número de víctimas recolectadas
    public static Resultado caminoMasVictimas(Grafo grafo, int origen, int destino) {
        int[] victimas = new int[grafo.n]; // Victimas[i] = máximo número de víctimas acumuladas al llegar a i
        int[] prev = new int[grafo.n];     // Prev[i] = nodo anterior en el mejor camino hacia i

        Arrays.fill(victimas, Integer.MIN_VALUE); // Inicializa víctimas con el peor caso
        Arrays.fill(prev, -1);                    // Inicializa sin predecesores
        victimas[origen] = grafo.victimas[origen]; // Se parte con las víctimas del nodo origen

        // Relajamos todas las aristas n-1 veces (algoritmo clásico de Bellman-Ford)
        for (int i = 0; i < grafo.n - 1; i++) {
            for (int u = 0; u < grafo.n; u++) {
                for (Arista arista : grafo.vecinos(u)) {
                    int v = arista.destino;  // Nodo destino
                    int nuevasVictimas = victimas[u] + grafo.victimas[v]; // Acumula víctimas al avanzar

                    // Si encontramos un camino con más víctimas, actualizamos
                    if (nuevasVictimas > victimas[v]) {
                        victimas[v] = nuevasVictimas;
                        prev[v] = u; // Guarda el nodo anterior en el mejor camino
                    }
                }
            }
        }

        // Reconstruimos el camino a partir de los predecesores
        List<Integer> camino = reconstruirCamino(prev, destino);
        return new Resultado(camino, -1, victimas[destino]); // -1 en distancia porque aquí se maximizan víctimas
    }

    // Método auxiliar para reconstruir el camino desde el arreglo 'prev'
    private static List<Integer> reconstruirCamino(int[] prev, int destino) {
        List<Integer> camino = new ArrayList<>();
        for (int at = destino; at != -1; at = prev[at]) camino.add(at); // Recorre hacia atrás desde el destino
        Collections.reverse(camino); // Invierte el camino para que sea desde origen a destino
        return camino;
    }
}
