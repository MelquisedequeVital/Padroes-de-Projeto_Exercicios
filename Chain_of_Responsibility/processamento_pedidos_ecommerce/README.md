# Processamento de pedidos de e-commerce

**Padrão:** Chain of Responsibility (comportamental)

## Problema

Um pedido de loja virtual passa por várias etapas antes de ser concluído: verificar o estoque, calcular o frete, aplicar descontos e processar o pagamento. Se uma etapa falhar (produto fora de estoque), o processamento deve parar. As etapas devem poder ser reordenadas, retiradas ou acrescentadas sem mexer nas outras.

## Solução

Cada etapa é uma subclasse de `ProcessamentoPedido`, a classe abstrata que guarda o próximo elo (`prox`) e, no `processar()` padrão, repassa o pedido adiante.

- `Estoque` confere se o pedido está em estoque. Se não estiver, cancela e **interrompe a cadeia** (não chama `super.processar`).
- `Frete` soma R$ 10 ao valor.
- `Descontos` subtrai R$ 5.
- `Pagamento` marca o pedido como pago e mostra o valor final.

O `App` monta o pipeline e envia o `Pedido` para o primeiro elo.

## Diagrama de classes

```mermaid
classDiagram
    class App {
        +main(args : String[]) void$
    }
    class ProcessamentoPedido {
        <<abstract>>
        #prox : ProcessamentoPedido
        +setProx(prox : ProcessamentoPedido) ProcessamentoPedido
        +processar(pedido : Pedido) void
    }
    class Estoque {
        +processar(pedido : Pedido) void
    }
    class Frete {
        +processar(pedido : Pedido) void
    }
    class Descontos {
        +processar(pedido : Pedido) void
    }
    class Pagamento {
        +processar(pedido : Pedido) void
    }
    class Pedido {
        -pedidoEmEstoque : boolean
        -freteCalculado : boolean
        -descontoAplicado : boolean
        -pagamentoRealizado : boolean
        -valorDoPedido : double
        +Pedido(valorDoPedido : double)
    }

    App ..> Pedido : cria
    App ..> ProcessamentoPedido : monta a cadeia
    ProcessamentoPedido o--> ProcessamentoPedido : prox
    ProcessamentoPedido <|-- Estoque
    ProcessamentoPedido <|-- Frete
    ProcessamentoPedido <|-- Descontos
    ProcessamentoPedido <|-- Pagamento
    ProcessamentoPedido ..> Pedido : processa
```

Os getters e setters de `Pedido` não aparecem no diagrama.

Cadeia montada no `App`:

```mermaid
flowchart LR
    Estoque --> Frete --> Descontos --> Pagamento
```

## Participantes

| Papel | Classe |
|---|---|
| Handler | `ProcessamentoPedido` |
| ConcreteHandler | `Estoque`, `Frete`, `Descontos`, `Pagamento` |
| Requisição | `Pedido` |
| Client | `App` |

## Saída esperada

No `App`, o pedido está marcado como fora de estoque, então a cadeia para no primeiro elo:

```text
Verificando estoque...
Pedido cancelado: Produto fora de estoque.
```

Com `pedido.setPedidoEmEstoque(true)`, o pedido de R$ 20 passa por todas as etapas e termina com o pagamento de R$ 25,0 (20 + 10 de frete − 5 de desconto).

## Organização das pastas

```text
src/atividade/
├── App.java
├── Pedido.java
└── chain/
    ├── ProcessamentoPedido.java
    ├── Estoque.java
    ├── Frete.java
    ├── Descontos.java
    └── Pagamento.java
```

Explicação geral do padrão: [../README.md](../README.md).
