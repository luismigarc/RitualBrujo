import java.util.*;

public class Dijkstra {

    // Calcula el camino más corto desde 'origen' hasta 'destino' en el grafo
    public static Resultado caminoMasCorto(Grafo grafo, int origen, int destino) {
        int[] dist = new int[grafo.n];  // Almacena la distancia mínima a cada nodo
        int[] prev = new int[grafo.n];  // Para reconstruir el camino más corto

        Arrays.fill(dist, Integer.MAX_VALUE); // Inicializa todas las distancias como infinito
        Arrays.fill(prev, -1);                // No hay predecesores inicialmente
        dist[origen] = 0;                     // La distancia al nodo origen es 0

        // Cola de prioridad: cada elemento es [nodo, distanciaActual]
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{origen, 0}); // Inicia con el nodo origen

        // Procesa los nodos según menor distancia
        while (!pq.isEmpty()) {
            int[] actual = pq.poll();     // Extrae el nodo con menor distancia
            int nodo = actual[0];
            int d = actual[1];

            // Si ya encontramos una mejor distancia antes, ignoramos este
            if (d > dist[nodo]) continue;

            // Explora todos los vecinos del nodo actual
            for (Arista arista : grafo.vecinos(nodo)) {
                int nuevoDist = dist[nodo] + arista.peso; // Nueva distancia acumulada
                // Si encontramos una mejor distancia, actualizamos
                if (nuevoDist < dist[arista.destino]) {
                    dist[arista.destino] = nuevoDist;
                    prev[arista.destino] = nodo;
                    pq.offer(new int[]{arista.destino, nuevoDist}); // Agrega a la cola
                }
            }
        }

        // Reconstruye el camino desde el arreglo de predecesores
        List<Integer> camino = reconstruirCamino(prev, destino);
        return new Resultado(camino, dist[destino], -1); // -1 porque este algoritmo no calcula víctimas
    }

    // Método auxiliar para reconstruir el camino desde el arreglo 'prev'
    private static List<Integer> reconstruirCamino(int[] prev, int destino) {
        List<Integer> camino = new ArrayList<>();
        for (int at = destino; at != -1; at = prev[at]) camino.add(at); // Recorre hacia atrás desde el destino
        Collections.reverse(camino); // Invierte el camino para que sea de origen a destino
        return camino;
    }
}
