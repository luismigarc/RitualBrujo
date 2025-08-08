import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Intro narrativa clara
        System.out.println("🧙‍♂️ Ritual del Brujo Duv Gonzaga 🐍");
        System.out.println("Debes ingresar el mapa de las aldeas y caminos para completar el ritual.");
        System.out.println("\n👉 Instrucciones:");
        System.out.println("1. En la primera línea escribe: número_de_aldeas número_de_caminos");
        System.out.println("2. Luego, una línea por cada camino con: origen destino distancia víctimas_en_destino");
        System.out.println("💡 Ejemplo:");
        System.out.println("7 8");
        System.out.println("0 1 4 3");
        System.out.println("0 2 2 0");
        System.out.println("1 3 5 5");
        System.out.println("2 3 8 5");
        System.out.println("2 4 10 1");
        System.out.println("3 5 2 4");
        System.out.println("5 6 3 0");
        System.out.println("4 5 2 4");
        System.out.println("\n📝 Pega tu input completo a continuación:");

        // Leer toda la entrada usando nextLine()
        List<String> lineas = new ArrayList<>();
        while (sc.hasNextLine()) {
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) break; // Termina cuando se da Enter en una línea vacía
            lineas.add(linea);
        }

        // Procesar input
        String[] partes = lineas.get(0).split("\\s+");
        int n = Integer.parseInt(partes[0]);
        int m = Integer.parseInt(partes[1]);

        Grafo grafo = new Grafo(n);

        for (int i = 1; i <= m; i++) {
            String[] datos = lineas.get(i).split("\\s+");
            int u = Integer.parseInt(datos[0]);
            int v = Integer.parseInt(datos[1]);
            int d = Integer.parseInt(datos[2]);
            int c = Integer.parseInt(datos[3]);
            grafo.agregarArista(u, v, d, c);
        }

        int origen = 0;
        int destino = n - 1;

        Resultado dijkstra = Dijkstra.caminoMasCorto(grafo, origen, destino);
        System.out.println("\n📏 Camino más corto: " + dijkstra.camino);
        System.out.println("Distancia total: " + dijkstra.distancia);

        Resultado bellman = BellmanFord.caminoMasVictimas(grafo, origen, destino);
        System.out.println("🩸 Camino con más víctimas: " + bellman.camino);
        System.out.println("Víctimas recolectadas: " + bellman.totalVictimas);

        // Exportar y visualizar PNG
        String rutaDOT = "C:\\Users\\Luism\\OneDrive\\Documentos\\Lenguajes y Compiladores\\grafo.dot";
        String rutaPNG = "C:\\Users\\Luism\\OneDrive\\Documentos\\Lenguajes y Compiladores\\grafo.png";

        GeneradorDOT.exportar(grafo, dijkstra, bellman, rutaDOT);
        ConvertidorDOT.convertirYMostrar(rutaDOT, rutaPNG);
    }
}
