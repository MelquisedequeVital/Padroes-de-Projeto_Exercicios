# Monitoramento do envio de pedidos

**Padrão:** State (comportamental)

## Problema

Um pedido passa por várias etapas até chegar ao cliente: preparação, transporte, recebimento e finalização. O que cada ação faz depende da etapa atual: a transportadora só pode avançar o pedido em certas etapas, e o cliente só pode confirmar o recebimento quando o pedido chegou. Controlar isso com `if`/`switch` sobre um campo de status espalharia as regras pelo código.

## Solução

Cada etapa é uma subclasse de `EstadoPedido`. O `Pedido` (contexto) guarda o estado atual e **delega** a ele as ações `acompanharPedido()`, `avançarEstado()` e `confirmarPedido()`. Os próprios estados decidem a transição chamando `mudarEstado(...)`.

- `Preparacao` → ao avançar, vai para `TransportadoraEstado`.
- `TransportadoraEstado` → ao avançar, vai para `Recebido`.
- `Recebido` → não avança sozinho; espera a confirmação do cliente. Se o cliente confirmar, vai para `Finalizado`; se não, volta para `Preparacao`.
- `Finalizado` → não avança mais.

Por padrão, `confirmarPedido()` na classe base avisa que a ação não é possível; só `Recebido` a sobrescreve.

`Cliente` e `Transportadora` são os clientes do padrão: cada um só chama métodos do `Pedido`.

## Diagrama de classes

```mermaid
classDiagram
    class Main {
        +main(args : String[]) void$
    }
    class Cliente {
        -nome : String
        -pedido : Pedido
        +confirmarPedido(confirmacao : boolean) void
        +acompanharPedido() void
        +setPedido(pedido : Pedido) void
    }
    class Transportadora {
        -nome : String
        -pedido : Pedido
        +setPedido(pedido : Pedido) void
        +avançarEstadoPedido() void
    }
    class Pedido {
        -preco : double
        -estado : EstadoPedido
        +Pedido(preco : double)
        +setEstado(estado : EstadoPedido) void
        +confirmarPedido(confirmacao : boolean) void
        +avançarEstado() void
        +acompanharPedido() void
    }
    class EstadoPedido {
        <<abstract>>
        #mudarEstado(estado : EstadoPedido, pedido : Pedido) void
        +acompanharPedido() void*
        +confirmarPedido(confirmacao : boolean, pedido : Pedido) void
        +avançarEstado(pedido : Pedido) void*
    }
    class Preparacao
    class TransportadoraEstado
    class Recebido {
        +confirmarPedido(confirmacao : boolean, pedido : Pedido) void
    }
    class Finalizado

    Main ..> Pedido : cria
    Main ..> Cliente : cria
    Main ..> Transportadora : cria
    Cliente --> Pedido
    Transportadora --> Pedido
    Pedido o--> EstadoPedido : estado atual
    EstadoPedido <|-- Preparacao
    EstadoPedido <|-- TransportadoraEstado
    EstadoPedido <|-- Recebido
    EstadoPedido <|-- Finalizado
    EstadoPedido ..> Pedido : setEstado(...)
```

`Preparacao`, `TransportadoraEstado` e `Finalizado` implementam `acompanharPedido()` e `avançarEstado()`; os métodos foram omitidos nessas classes para o diagrama ficar mais limpo.

## Diagrama de estados

```mermaid
stateDiagram-v2
    [*] --> Preparacao
    Preparacao --> TransportadoraEstado : avançarEstado()
    TransportadoraEstado --> Recebido : avançarEstado()
    Recebido --> Finalizado : confirmarPedido(true)
    Recebido --> Preparacao : confirmarPedido(false)
    Finalizado --> [*]
```

## Participantes

| Papel | Classe |
|---|---|
| Context | `Pedido` |
| State | `EstadoPedido` |
| ConcreteState | `Preparacao`, `TransportadoraEstado`, `Recebido`, `Finalizado` |
| Client | `Cliente`, `Transportadora` (e `Main`, que monta o cenário) |

## Saída esperada

```text
Pedido em estado de preparação
Pedido pego pela transportadora
Pedido recebido a espera de confirmação
Pedido confirmado
Pedido finalizado com sucesso
```

## Organização das pastas

```text
src/atividade/
├── Main.java
├── Cliente.java
├── Pedido.java
├── Transportadora.java
└── estados/
    ├── EstadoPedido.java
    ├── Preparacao.java
    ├── TransportadoraEstado.java
    ├── Recebido.java
    └── Finalizado.java
```

Explicação geral do padrão: [../README.md](../README.md).
