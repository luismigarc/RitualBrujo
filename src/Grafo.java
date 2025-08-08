import java.util.*;

public class Grafo {
    int n; // Número de nodos (aldeas)
    List<Arista>[] adyacencia; // Lista de adyacencia para representar las conexiones entre nodos
    int[] victimas; // Número de víctimas en cada aldea (nodo)

    // Constructor: inicializa el grafo con n nodos
    public Grafo(int n) {
        this.n = n;
        adyacencia = new ArrayList[n];
        for (int i = 0; i < n; i++) adyacencia[i] = new ArrayList<>(); // Inicializa la lista de vecinos por nodo
        victimas = new int[n]; // Inicializa el arreglo de víctimas
    }

    // Agrega una arista desde el nodo u al nodo v con el peso dado y guarda las víctimas de v
    public void agregarArista(int u, int v, int peso, int victimasEnV) {
        adyacencia[u].add(new Arista(v, peso)); // Agrega la conexión desde u a v
        victimas[v] = victimasEnV; // Asigna el número de víctimas al nodo destino
    }

    // Devuelve la lista de vecinos (aristas) de un nodo dado
    public List<Arista> vecinos(int nodo) {
        return adyacencia[nodo];
    }
}
