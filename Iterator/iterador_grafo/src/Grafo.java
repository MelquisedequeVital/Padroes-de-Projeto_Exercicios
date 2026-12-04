import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Grafo<T> implements GrafoIteravel<T> {
    private final Map<T, List<T>> adjacencias = new LinkedHashMap<>();

    public void adicionarVertice(T v) {
        adjacencias.putIfAbsent(v, new ArrayList<>());
    }

    public void adicionarAresta(T origem, T destino) {
        adicionarVertice(origem);
        adicionarVertice(destino);
        adjacencias.get(origem).add(destino);
    }

    public List<T> getAdjacentes(T v) {
        List<T> adj = adjacencias.get(v);
        return adj == null ? List.of() : Collections.unmodifiableList(adj);
    }

    public boolean contemVertice(T v) {
        return adjacencias.containsKey(v);
    }

    @Override
    public IteradorGrafo<T> criarIteradorBFS(T inicio) {
        return new IteradorBFS<>(this, inicio);
    }

    @Override
    public IteradorGrafo<T> criarIteradorDFS(T inicio) {
        return new IteradorDFS<>(this, inicio);
    }
}
