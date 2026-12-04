# Iterator

**Categoria:** comportamental

## O que é

O Iterator permite **percorrer os elementos de uma coleção sem expor como ela é guardada por dentro** (lista, pilha, árvore, grafo...).

A lógica de percurso sai da coleção e vai para um objeto separado, o **iterador**. Ele guarda a posição atual e sabe qual é o próximo elemento. Assim, a mesma coleção pode ter vários percursos diferentes (por exemplo, em largura e em profundidade), e vários iteradores podem andar pela mesma coleção ao mesmo tempo, cada um no seu ritmo.

## Quando usar

- Quando a coleção tem uma estrutura complexa e você quer escondê-la do cliente.
- Quando a mesma coleção precisa de mais de uma forma de percurso.
- Quando o código cliente deve funcionar com coleções diferentes usando a mesma interface (`hasNext()` / `next()`).

## Participantes

- **Iterator:** interface com as operações de percurso (`hasNext()`, `next()`).
- **ConcreteIterator:** implementa um algoritmo de percurso e guarda o estado dele (posição atual, elementos visitados...).
- **IterableCollection (Aggregate):** interface com o método que cria iteradores.
- **ConcreteCollection:** a coleção de verdade. Devolve um iterador concreto ligado a ela.
- **Client:** usa as coleções e os iteradores só pelas interfaces.

## UML

```mermaid
classDiagram
    class Client
    class IterableCollection {
        <<interface>>
        +criarIterador() Iterator
    }
    class ConcreteCollection {
        +criarIterador() Iterator
    }
    class Iterator {
        <<interface>>
        +hasNext() boolean
        +next() Elemento
    }
    class ConcreteIterator {
        -colecao : ConcreteCollection
        -estadoDoPercurso
        +hasNext() boolean
        +next() Elemento
    }

    Client --> IterableCollection
    Client --> Iterator
    IterableCollection <|.. ConcreteCollection
    Iterator <|.. ConcreteIterator
    ConcreteCollection ..> ConcreteIterator : cria
    ConcreteIterator --> ConcreteCollection
```

Uso típico pelo cliente:

```java
Iterator it = colecao.criarIterador();
while (it.hasNext()) {
    Elemento e = it.next();
    // ...
}
```

Em Java, as interfaces `java.util.Iterator` e `java.lang.Iterable` já são uma implementação desse padrão: é por causa delas que o `for (x : lista)` funciona.

## Vantagens e desvantagens

| Vantagens | Desvantagens |
|---|---|
| A coleção cuida dos dados, o iterador cuida do percurso (responsabilidade única) | É exagero para coleções simples |
| Novos percursos entram sem mudar a coleção (Aberto/Fechado) | Pode ser menos eficiente que acessar a estrutura diretamente |
| Vários percursos ao mesmo tempo, cada um com seu próprio estado | |
| O percurso pode ser pausado e continuado depois | |

## Exercícios desta pasta

| Exercício | Coleção | Interface da coleção | Iterator | Iteradores concretos |
|---|---|---|---|---|
| [iterador_grafo](iterador_grafo) | `Grafo<T>` | `GrafoIteravel<T>` | `IteradorGrafo<T>` | `IteradorBFS`, `IteradorDFS` |

## Referência

[Iterator, Refactoring Guru](https://refactoring.guru/pt-br/design-patterns/iterator)
