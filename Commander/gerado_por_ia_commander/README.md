# SmartHub: painel de automação residencial

**Padrão:** Command (comportamental)

O enunciado está em [[PPS]-exercicio-command-smarthub.pdf]([PPS]-exercicio-command-smarthub.pdf).

## Problema

Um painel de automação tem botões que precisam controlar dispositivos de fabricantes diferentes (lâmpada, ar-condicionado). As classes dos dispositivos não podem ser modificadas, e o painel não deve depender delas: deve ser possível trocar a ação de um botão e **desfazer** a última ação.

## Solução

Cada ação vira um objeto que implementa `Comando` (`executar()` e `desfazer()`):

- `LigarLuzComando` acende a `Lampada` em `executar()` e a apaga em `desfazer()`.
- `TemperaturaComando` guarda a temperatura anterior do `ArCondicionado` antes de mudar, e a restaura em `desfazer()`.

O `Painel` (invocador) guarda um comando por botão e lembra o último executado. Ele só conhece a interface `Comando`, nunca os dispositivos. O `App` (cliente) cria os dispositivos, monta os comandos e os coloca nos botões.

## Diagrama de classes

```mermaid
classDiagram
    class App {
        +main(args : String[]) void$
    }
    class Painel {
        -botoes : Comando[]
        -ultimo : Comando
        +setComando(slot : int, c : Comando) void
        +pressionar(slot : int) void
        +desfazer() void
    }
    class Comando {
        <<interface>>
        +executar() void
        +desfazer() void
    }
    class LigarLuzComando {
        -lampada : Lampada
        +LigarLuzComando(lampada : Lampada)
        +executar() void
        +desfazer() void
    }
    class TemperaturaComando {
        -ar : ArCondicionado
        -graus : int
        -grausAnterior : int
        +TemperaturaComando(ar : ArCondicionado, graus : int)
        +executar() void
        +desfazer() void
    }
    class Lampada {
        -local : String
        +Lampada(local : String)
        +acender() void
        +apagar() void
    }
    class ArCondicionado {
        -temperatura : int
        +setTemperatura(graus : int) void
        +getTemperatura() int
    }

    App ..> Painel : cria
    App ..> LigarLuzComando : cria
    App ..> TemperaturaComando : cria
    App ..> Lampada : cria
    App ..> ArCondicionado : cria
    Painel o--> "0..4" Comando : botoes
    Comando <|.. LigarLuzComando
    Comando <|.. TemperaturaComando
    LigarLuzComando --> Lampada : lampada
    TemperaturaComando --> ArCondicionado : ar
```

Há também uma versão em imagem, com notas dos métodos: [diagrama-solucao-command.png](diagrama-solucao-command.png).

## Participantes

| Papel | Classe |
|---|---|
| Command | `Comando` |
| ConcreteCommand | `LigarLuzComando`, `TemperaturaComando` |
| Receiver | `Lampada`, `ArCondicionado` |
| Invoker | `Painel` |
| Client | `App` |

## Saída esperada

```text
>> Botão 1 pressionado
Lâmpada sala: ACESA
>> Botão 2 pressionado
Ar-condicionado: 22 °C
>> Desfazer
Ar-condicionado: 26 °C
```

## Organização das pastas

```text
src/
├── App.java
├── comandos/
│   ├── Comando.java
│   ├── LigarLuzComando.java
│   └── TemperaturaComando.java
├── dispositivos/
│   ├── ArCondicionado.java
│   └── Lampada.java
└── painel/
    └── Painel.java
```

Explicação geral do padrão: [../README.md](../README.md).
