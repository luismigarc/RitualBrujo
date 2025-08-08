import java.util.List;

public class Resultado {
    public List<Integer> camino; // Lista de aldeas en el camino
    public int distancia;        // Peso total (Dijkstra)
    public int totalVictimas;    // Total de víctimas (Bellman-Ford)

    public Resultado(List<Integer> camino, int distancia, int totalVictimas) {
        this.camino = camino;
        this.distancia = distancia;
        this.totalVictimas = totalVictimas;
    }
}
