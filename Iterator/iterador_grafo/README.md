# Iterador de grafo (BFS e DFS)

**Padrão:** Iterator (comportamental)

## Problema

Um grafo direcionado, guardado como lista de adjacência, precisa ser percorrido de duas formas: **em largura (BFS)** e **em profundidade (DFS)**. O cliente não deve conhecer a estrutura interna do grafo, e novos percursos devem poder ser criados sem mudar a lógica do `Grafo`.

## Solução

Cada percurso vira um iterador com a interface `IteradorGrafo<T>` (`hasNext()` e `next()`):

- `IteradorBFS` guarda uma **fila** e o conjunto de visitados. Cada `next()` é uma volta do laço do BFS.
- `IteradorDFS` guarda uma **pilha** e o conjunto de visitados. Os vizinhos entram na pilha em ordem inversa, para o primeiro vizinho sair primeiro.

O `Grafo<T>` implementa `GrafoIteravel<T>` e só cria os iteradores (`criarIteradorBFS` e `criarIteradorDFS`). O `App` percorre o grafo usando só a interface do iterador.

## Diagrama de classes

```mermaid
classDiagram
    class App {
        +main(args : String[]) void$
        -imprimir(it : IteradorGrafo~Integer~) void$
    }
    class GrafoIteravel~T~ {
        <<interface>>
        +criarIteradorBFS(inicio : T) IteradorGrafo~T~
        +criarIteradorDFS(inicio : T) IteradorGrafo~T~
    }
    class IteradorGrafo~T~ {
        <<interface>>
        +hasNext() boolean
        +next() T
    }
    class Grafo~T~ {
        -adjacencias : Map~T, List~T~~
        +adicionarVertice(v : T) void
        +adicionarAresta(origem : T, destino : T) void
        +getAdjacentes(v : T) List~T~
        +contemVertice(v : T) boolean
        +criarIteradorBFS(inicio : T) IteradorGrafo~T~
        +criarIteradorDFS(inicio : T) IteradorGrafo~T~
    }
    class IteradorBFS~T~ {
        -grafo : Grafo~T~
        -fila : Queue~T~
        -visitados : Set~T~
        +IteradorBFS(grafo : Grafo~T~, inicio : T)
        +hasNext() boolean
        +next() T
    }
    class IteradorDFS~T~ {
        -grafo : Grafo~T~
        -pilha : Deque~T~
        -visitados : Set~T~
        +IteradorDFS(grafo : Grafo~T~, inicio : T)
        +hasNext() boolean
        +next() T
        -descartarVisitados() void
    }

    App --> GrafoIteravel : pede iterador
    App --> IteradorGrafo : percorre
    GrafoIteravel <|.. Grafo
    IteradorGrafo <|.. IteradorBFS
    IteradorGrafo <|.. IteradorDFS
    Grafo ..> IteradorBFS : cria
    Grafo ..> IteradorDFS : cria
    IteradorBFS --> Grafo : grafo
    IteradorDFS --> Grafo : grafo
```

O arquivo [diagrama.md](diagrama.md) tem o mesmo diagrama com o pseudocódigo de cada método.

## Participantes

| Papel | Classe |
|---|---|
| IterableCollection (Aggregate) | `GrafoIteravel` |
| ConcreteCollection | `Grafo` |
| Iterator | `IteradorGrafo` |
| ConcreteIterator | `IteradorBFS`, `IteradorDFS` |
| Client | `App` |

## Saída esperada

Para o grafo com as arestas 10→5, 10→15, 5→3, 5→8, 3→2, 3→4, 8→7, 8→9, 7→6, 15→12, 15→18, 12→14, começando no 10:

```text
BFS: 10, 5, 15, 3, 8, 12, 18, 2, 4, 7, 9, 14, 6
DFS: 10, 5, 3, 2, 4, 8, 7, 6, 9, 15, 12, 14, 18
```

## Organização das pastas

```text
src/
├── App.java
├── Grafo.java
├── GrafoIteravel.java
├── IteradorBFS.java
├── IteradorDFS.java
└── IteradorGrafo.java
```

Explicação geral do padrão: [../README.md](../README.md).
