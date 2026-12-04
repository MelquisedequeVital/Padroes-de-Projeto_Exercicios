public class App {
    public static void main(String[] args) {
        Grafo<Integer> grafo = new Grafo<>();
        // arestas da Figura 1
        grafo.adicionarAresta(10, 5);
        grafo.adicionarAresta(10, 15);
        grafo.adicionarAresta(5, 3);
        grafo.adicionarAresta(5, 8);
        grafo.adicionarAresta(3, 2);
        grafo.adicionarAresta(3, 4);
        grafo.adicionarAresta(8, 7);
        grafo.adicionarAresta(8, 9);
        grafo.adicionarAresta(7, 6);
        grafo.adicionarAresta(15, 12);
        grafo.adicionarAresta(15, 18);
        grafo.adicionarAresta(12, 14);



        System.out.print("BFS: ");
        imprimir(grafo.criarIteradorBFS(10));

        System.out.print("DFS: ");
        imprimir(grafo.criarIteradorDFS(10));
    }

    private static void imprimir(IteradorGrafo<Integer> it) {
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(it.next());
        }
        System.out.println(sb);
    }
}
