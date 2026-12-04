import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;

public class IteradorBFS<T> implements IteradorGrafo<T> {
    private final Grafo<T> grafo;
    private final Queue<T> fila = new ArrayDeque<>();
    private final Set<T> visitados = new HashSet<>();

    public IteradorBFS(Grafo<T> grafo, T inicio) {
        this.grafo = grafo;
        if (grafo.contemVertice(inicio)) {
            fila.add(inicio);
            visitados.add(inicio);
        }
    }

    @Override
    public boolean hasNext() {
        return !fila.isEmpty();
    }

    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        T v = fila.remove();
        for (T w : grafo.getAdjacentes(v)) {
            if (!visitados.contains(w)) {
                visitados.add(w);
                fila.add(w);
            }
        }
        return v;
    }
}
