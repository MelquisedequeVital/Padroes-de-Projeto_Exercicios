# Máquina de Turing (busy beaver de 2 estados)

**Padrão:** State (comportamental)

## Problema

Uma máquina de Turing lê e escreve em uma fita, anda para a esquerda ou para a direita, e o que ela faz em cada passo depende do **estado atual** e do símbolo lido. O programa simulado é o *busy beaver* de 2 estados:

| Estado | Lê 0 | Lê 1 |
|---|---|---|
| A | escreve 1, direita, vai para B | escreve 1, esquerda, vai para B |
| B | escreve 1, esquerda, vai para A | escreve 1, direita, vai para **Halt** |

## Solução

Cada linha da tabela vira uma classe que implementa `EstadoMaquina`. O método `processar(maquina)` lê o símbolo atual, escreve, move a cabeça, conta o passo e troca o estado da máquina.

- `A` e `B` implementam as regras da tabela e devolvem `true` (continuar).
- `Halt` imprime o número de passos e devolve `false` (parar).

A `Maquina` (contexto) guarda a fita (um vetor de `boolean`), a posição da cabeça, o contador de passos e o estado atual. O laço em `processar()` só repete `estado.processar(this)` até um estado mandar parar.

## Diagrama de classes

```mermaid
classDiagram
    class App {
        +main(args : String[]) void$
    }
    class Maquina {
        -estado : EstadoMaquina
        -fita : boolean[]
        -posicao : int
        -passos : int
        +Maquina(estadoInicial : EstadoMaquina)
        +escreverNaFita(valor : boolean) void
        +getValorAtual() boolean
        +moverParaEsquerda() void
        +moverParaDireita() void
        +processar() void
        +setEstado(estado : EstadoMaquina) void
        +addPasso() void
        +getPassos() int
    }
    class EstadoMaquina {
        <<interface>>
        +processar(maq : Maquina) boolean
    }
    class A {
        +processar(maq : Maquina) boolean
    }
    class B {
        +processar(maq : Maquina) boolean
    }
    class Halt {
        +processar(maq : Maquina) boolean
    }

    App ..> Maquina : cria
    App ..> A : estado inicial
    Maquina o--> EstadoMaquina : estado atual
    EstadoMaquina <|.. A
    EstadoMaquina <|.. B
    EstadoMaquina <|.. Halt
    EstadoMaquina ..> Maquina : lê, escreve, move, setEstado
```

## Diagrama de estados

```mermaid
stateDiagram-v2
    [*] --> A
    A --> B : lê 0 → 1, D / lê 1 → 1, E
    B --> A : lê 0 → 1, E
    B --> Halt : lê 1 → 1, D
    Halt --> [*]
```

## Participantes

| Papel | Classe |
|---|---|
| Context | `Maquina` |
| State | `EstadoMaquina` |
| ConcreteState | `A`, `B`, `Halt` |
| Client | `App` |

## Saída esperada

O busy beaver de 2 estados para depois de 6 passos, deixando quatro 1 na fita:

```text
6
```

## Organização das pastas

```text
src/turing/
├── App.java
├── Maquina.java
├── EstadoMaquina.java
├── A.java
├── B.java
└── Halt.java
```

Explicação geral do padrão: [../README.md](../README.md).
