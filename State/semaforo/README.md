# Semáforo

**Padrão:** State (comportamental)

## Problema

Um semáforo alterna entre verde, amarelo e vermelho, e cada cor tem um tempo diferente e uma forma diferente de aparecer no visor. Com um campo `cor` e vários `if`, cada nova regra (uma cor piscante, por exemplo) obrigaria a mexer em todos os condicionais.

## Solução

Cada cor é uma subclasse de `EstadoSemaforo`, com o seu tempo e o seu jeito de se exibir:

| Estado | Tempo | Próximo estado |
|---|---|---|
| `Verde` | 3 s | `Amarelo` |
| `Amarelo` | 1 s | `Vermelho` |
| `Vermelho` | 5 s | `Verde` |

O `Semaforo` (contexto) começa no `Verde` e, em `start(...)`, chama repetidamente `estado.mostrarSinal(this)`. Cada estado exibe a cor, faz a contagem regressiva e define o próximo estado com `efetuarTransicao(...)`. O `Semaforo` não sabe qual é a ordem das cores: essa regra fica nos estados.

## Diagrama de classes

```mermaid
classDiagram
    class Main {
        +main(args : String[]) void$
    }
    class Semaforo {
        -numTombamento : String
        -estadoSemaforo : EstadoSemaforo
        +Semaforo(numTombamento : String)
        +setEstado(estado : EstadoSemaforo) void
        +start() void
        +start(time_in_seconds : int) void
    }
    class EstadoSemaforo {
        <<abstract>>
        #tempo : int
        +EstadoSemaforo(tempo : int)
        +exibir() void*
        +mostrarSinal(semaforo : Semaforo) void*
        +efetuarTransicao(semaforo : Semaforo, estado : EstadoSemaforo) void
        +showVisorRegressivo(tempo : int) void
        +getTempo() int
    }
    class Verde {
        +exibir() void
        +mostrarSinal(semaforo : Semaforo) void
    }
    class Amarelo {
        +exibir() void
        +mostrarSinal(semaforo : Semaforo) void
    }
    class Vermelho {
        +exibir() void
        +mostrarSinal(semaforo : Semaforo) void
    }

    Main ..> Semaforo : cria
    Semaforo o--> EstadoSemaforo : estado atual
    EstadoSemaforo <|-- Verde
    EstadoSemaforo <|-- Amarelo
    EstadoSemaforo <|-- Vermelho
    EstadoSemaforo ..> Semaforo : setEstado(...)
    Verde ..> Amarelo : cria
    Amarelo ..> Vermelho : cria
    Vermelho ..> Verde : cria
```

Os getters e setters de `numTombamento` e os `toString()` dos estados não aparecem no diagrama.

## Diagrama de estados

```mermaid
stateDiagram-v2
    [*] --> Verde
    Verde --> Amarelo : após 3 s
    Amarelo --> Vermelho : após 1 s
    Vermelho --> Verde : após 5 s
```

## Participantes

| Papel | Classe |
|---|---|
| Context | `Semaforo` |
| State | `EstadoSemaforo` |
| ConcreteState | `Verde`, `Amarelo`, `Vermelho` |
| Client | `Main` |

> `Main` chama `start()` sem argumentos, que simula 1.000.000 de segundos. Para um teste rápido, use `start(20)`, por exemplo.

## Organização das pastas

```text
src/semaforo/
├── Main.java
├── Semaforo.java
└── estados/
    ├── EstadoSemaforo.java
    ├── Verde.java
    ├── Amarelo.java
    └── Vermelho.java
```

Explicação geral do padrão: [../README.md](../README.md).
