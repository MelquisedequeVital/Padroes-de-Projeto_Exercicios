# Command

**Categoria:** comportamental

## O que é

O Command **transforma um pedido em um objeto** que guarda tudo o que é preciso para executá-lo: qual objeto vai fazer o trabalho, qual método chamar e com quais parâmetros.

Como o pedido vira um objeto, ele pode ser passado como parâmetro, guardado em uma fila, registrado em um histórico e **desfeito**. Quem dispara o pedido (o **invocador**, como um botão) não precisa saber quem faz o trabalho de verdade (o **receptor**).

## Quando usar

- Quando objetos (botões, menus, atalhos) devem disparar operações sem conhecer quem as executa.
- Quando é preciso **desfazer/refazer** operações.
- Quando as operações devem ser enfileiradas, agendadas ou executadas mais tarde.
- Quando se quer guardar um histórico das operações feitas.

## Participantes

- **Command:** interface com o método `executar()` (e, se houver, `desfazer()`).
- **ConcreteCommand:** guarda a referência para o receptor e os parâmetros, e chama o método certo dele.
- **Receiver:** a classe que sabe fazer o trabalho de verdade (a regra de negócio).
- **Invoker:** guarda comandos e dispara `executar()` sem saber o que eles fazem.
- **Client:** cria os comandos concretos, liga cada um ao receptor e entrega ao invocador.

## UML

```mermaid
classDiagram
    class Client
    class Invoker {
        -comando : Command
        +setComando(c : Command)
        +executarComando()
    }
    class Command {
        <<interface>>
        +executar()
        +desfazer()
    }
    class ConcreteCommand {
        -receptor : Receiver
        -parametros
        +executar()
        +desfazer()
    }
    class Receiver {
        +operacao(a, b, c)
    }

    Client ..> ConcreteCommand : cria
    Client ..> Receiver : cria
    Invoker o--> Command
    Command <|.. ConcreteCommand
    ConcreteCommand --> Receiver : receptor.operacao(...)
```

Fluxo de uma chamada:

```mermaid
sequenceDiagram
    participant C as Client
    participant I as Invoker
    participant Cmd as ConcreteCommand
    participant R as Receiver
    C->>I: setComando(new ConcreteCommand(receptor))
    I->>Cmd: executar()
    Cmd->>R: operacao()
    I->>Cmd: desfazer()
    Cmd->>R: operação inversa
```

## Vantagens e desvantagens

| Vantagens | Desvantagens |
|---|---|
| Separa quem dispara a operação de quem a executa | Cria uma camada a mais entre invocador e receptor |
| Permite desfazer/refazer, filas e execução adiada | Muitas classes de comando pequenas |
| Novos comandos entram sem mudar o invocador (Aberto/Fechado) | |
| Comandos simples podem ser combinados em um comando composto (macro) | |

## Exercícios desta pasta

| Exercício | Invoker | Command | Comandos concretos | Receivers |
|---|---|---|---|---|
| [gerado_por_ia_commander](gerado_por_ia_commander) | `Painel` | `Comando` | `LigarLuzComando`, `TemperaturaComando` | `Lampada`, `ArCondicionado` |

> A pasta se chama `Commander`, mas o nome do padrão é **Command**.

## Referência

[Command, Refactoring Guru](https://refactoring.guru/pt-br/design-patterns/command)
