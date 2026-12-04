import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

public class IteradorDFS<T> implements IteradorGrafo<T> {
    private final Grafo<T> grafo;
    private final Deque<T> pilha = new ArrayDeque<>();
    private final Set<T> visitados = new HashSet<>();

    public IteradorDFS(Grafo<T> grafo, T inicio) {
        this.grafo = grafo;
        if (grafo.contemVertice(inicio)) {
            pilha.push(inicio);
        }
    }

    @Override
    public boolean hasNext() {
        descartarVisitados();
        return !pilha.isEmpty();
    }

    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        T v = pilha.pop();
        visitados.add(v);
        List<T> adj = grafo.getAdjacentes(v);
        // ordem inversa: o primeiro vizinho fica no topo da pilha
        for (int i = adj.size() - 1; i >= 0; i--) {
            T w = adj.get(i);
            if (!visitados.contains(w)) {
                pilha.push(w);
            }
        }
        return v;
    }

    // tira do topo os vértices que já foram visitados por outro caminho
    private void descartarVisitados() {
        while (!pilha.isEmpty() && visitados.contains(pilha.peek())) {
            pilha.pop();
        }
    }
}
