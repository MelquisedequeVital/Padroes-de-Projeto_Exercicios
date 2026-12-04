# Iterador de Grafo: diagrama de classes (Iterator)

Padrão usado: **Iterator**.

```mermaid
classDiagram
    class App {
        +main(args String[]) void
    }

    class GrafoIteravel~T~ {
        <<interface>>
        +criarIteradorBFS(inicio T) IteradorGrafo~T~
        +criarIteradorDFS(inicio T) IteradorGrafo~T~
    }

    class IteradorGrafo~T~ {
        <<interface>>
        +hasNext() boolean
        +next() T
    }

    class Grafo~T~ {
        -adjacencias Map~T, List~T~~
        +adicionarVertice(v T) void
        +adicionarAresta(origem T, destino T) void
        +getAdjacentes(v T) List~T~
        +contemVertice(v T) boolean
        +criarIteradorBFS(inicio T) IteradorGrafo~T~
        +criarIteradorDFS(inicio T) IteradorGrafo~T~
    }

    class IteradorBFS~T~ {
        -grafo Grafo~T~
        -fila Queue~T~
        -visitados Set~T~
        +IteradorBFS(grafo Grafo~T~, inicio T)
        +hasNext() boolean
        +next() T
    }

    class IteradorDFS~T~ {
        -grafo Grafo~T~
        -pilha Deque~T~
        -visitados Set~T~
        +IteradorDFS(grafo Grafo~T~, inicio T)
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

Papéis do padrão:

| Papel no Iterator   | Classe            |
|---------------------|-------------------|
| Aggregate           | `GrafoIteravel`   |
| ConcreteAggregate   | `Grafo`           |
| Iterator            | `IteradorGrafo`   |
| ConcreteIterator    | `IteradorBFS`, `IteradorDFS` |
| Client              | `App`             |

## Notas dos métodos

**`Grafo.criarIteradorBFS(inicio)`** / **`criarIteradorDFS(inicio)`**
```
return new IteradorBFS(this, inicio)   // ou new IteradorDFS(this, inicio)
```

**`IteradorBFS(grafo, inicio)`**: preparo do Código 1
```
fila.add(inicio)
visitados.add(inicio)
```

**`IteradorBFS.hasNext()`**
```
return !fila.isEmpty()
```

**`IteradorBFS.next()`**: uma volta do laço do Código 1
```
if (!hasNext()) throw new NoSuchElementException()
v = fila.remove()
for (w : grafo.getAdjacentes(v))
    if (!visitados.contains(w)) {
        visitados.add(w)
        fila.add(w)
    }
return v
```

**`IteradorDFS(grafo, inicio)`**: preparo do Código 2
```
pilha.push(inicio)
```

**`IteradorDFS.hasNext()`**
```
descartarVisitados()   // tira do topo os vértices já visitados
return !pilha.isEmpty()
```

**`IteradorDFS.next()`**: uma volta do laço do Código 2
```
if (!hasNext()) throw new NoSuchElementException()
v = pilha.pop()
visitados.add(v)
adj = grafo.getAdjacentes(v)
for (i = adj.size() - 1; i >= 0; i--)        // ordem inversa: o 1º vizinho fica no topo
    if (!visitados.contains(adj.get(i))) pilha.push(adj.get(i))
return v
```

**`App.main()`**
```
Grafo<Integer> g = new Grafo<>()
// arestas da Figura 1: 10→5, 10→15, 5→3, 5→8, 3→2, 3→4, 8→7, 8→9, 7→6, 15→12, 15→18, 12→14

IteradorGrafo<Integer> bfs = g.criarIteradorBFS(10)
while (bfs.hasNext()) print(bfs.next())   // 10 5 15 3 8 12 18 2 4 7 9 14 6

IteradorGrafo<Integer> dfs = g.criarIteradorDFS(10)
while (dfs.hasNext()) print(dfs.next())   // 10 5 3 2 4 8 7 6 9 15 12 14 18
```

## Por que Iterator

- O cliente percorre o grafo só com `hasNext()` e `next()`, sem saber que por dentro há uma lista de adjacência.
- Cada percurso fica na sua própria classe. A fila do BFS e a pilha do DFS saem do `Grafo` e passam a ser o estado de cada iterador.
- Dá para ter vários iteradores ao mesmo tempo no mesmo grafo, cada um com seu próprio estado.
- Um percurso novo (por exemplo, ordenação topológica) é só mais uma classe que implementa `IteradorGrafo`. A lógica do `Grafo` não muda, como pede o enunciado.
