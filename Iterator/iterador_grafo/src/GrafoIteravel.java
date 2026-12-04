public interface GrafoIteravel<T> {
    IteradorGrafo<T> criarIteradorBFS(T inicio);

    IteradorGrafo<T> criarIteradorDFS(T inicio);
}
