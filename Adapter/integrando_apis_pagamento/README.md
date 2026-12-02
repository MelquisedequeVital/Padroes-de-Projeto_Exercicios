# Integrando APIs de pagamento

**Padrão:** Adapter (estrutural)

## Problema

Uma plataforma de e-commerce precisa usar vários provedores de pagamento (Stripe, Mercado Pago e PayPal). Cada um tem métodos diferentes, e o código deles não pode ser modificado.

## Solução

A plataforma usa só a interface `ProvedorPagamento`. O `StripeAdapter` implementa essa interface e traduz cada chamada para a `StripeAPI`. Para usar outro provedor, basta criar um novo adapter.

Neste exercício, o provedor implementado é o Stripe. A `StripeAPI` é simulada com prints.

## Diagrama de classes

```mermaid
classDiagram
    class App {
        +main(args : String[]) void$
    }
    class SistemaPagamento {
        -provedor : ProvedorPagamento
        +SistemaPagamento(provedor : ProvedorPagamento)
        +processarPagamento(pagamento : DadosPagamento) boolean
        +verificarStatusTransacao(idTransacao : String) String
        +estornarPagamentos(idTransacao : String) boolean
        +validarDadosCliente(dadosCliente : String) boolean
    }
    class ProvedorPagamento {
        <<interface>>
        +processarPagamento(pagamento : DadosPagamento) boolean
        +verificarStatusTransacao(idTransacao : String) String
        +estornarPagamentos(idTransacao : String) boolean
        +validarDadosCliente(dadosCliente : String) boolean
    }
    class StripeAdapter {
        -api : StripeAPI
        +StripeAdapter()
        +processarPagamento(pagamento : DadosPagamento) boolean
        +verificarStatusTransacao(idTransacao : String) String
        +estornarPagamentos(idTransacao : String) boolean
        +validarDadosCliente(dadosCliente : String) boolean
    }
    class StripeAPI {
        -apiKey : String
        +StripeAPI(apiKey : String)
        +criarPagamento(solicitacao : StripeSolicitacao) StripeResposta
        +obterStatus(idTransacao : String) String
        +estornarTransacao(idTransacao : String) StripeResposta
        +validarCliente(email : String, numCartao : String) boolean
    }
    class StripeSolicitacao {
        +quantia : double
        +moeda : String
        +descricao : String
        +StripeSolicitacao(quantia : double, moeda : String, descricao : String)
    }
    class StripeResposta {
        +success : boolean
        +id : String
        +status : String
        +StripeResposta(success : boolean, id : String, status : String)
    }
    class DadosPagamento {
        +idPedido : String
        +valor : double
        +moeda : String
        +dadosCliente : String
        +DadosPagamento(id : String, valor : double, moeda : String, cliente : String)
    }

    App ..> SistemaPagamento : cria
    App ..> StripeAdapter : cria
    App ..> DadosPagamento : cria
    SistemaPagamento o--> ProvedorPagamento : provedor
    SistemaPagamento ..> DadosPagamento : usa
    ProvedorPagamento ..> DadosPagamento : usa
    ProvedorPagamento <|.. StripeAdapter
    StripeAdapter *--> StripeAPI : api
    StripeAdapter ..> DadosPagamento : usa
    StripeAdapter ..> StripeSolicitacao : cria
    StripeAdapter ..> StripeResposta : usa
    StripeAPI ..> StripeSolicitacao : recebe
    StripeAPI ..> StripeResposta : devolve
```

Os getters e setters não aparecem no diagrama.

## Participantes

| Papel | Classe |
|---|---|
| Target (interface comum) | `ProvedorPagamento` |
| Adapter (tradutor) | `StripeAdapter` |
| Adaptee (API existente) | `StripeAPI` |
| Client (quem usa) | `SistemaPagamento` |

## Organização das pastas

```text
src/pps/
├── App.java
├── DadosPagamento.java
├── SistemaPagamento.java
├── adapter/
│   ├── ProvedorPagamento.java
│   └── StripeAdapter.java
└── stripe/
    ├── StripeAPI.java
    ├── StripeResposta.java
    └── StripeSolicitacao.java
```
