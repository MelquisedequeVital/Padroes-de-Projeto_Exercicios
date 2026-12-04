# Processamento de transações de pagamento

**Padrões:** Strategy (comportamental) + Chain of Responsibility (comportamental)

## Problema

Uma transação entre dois usuários passa por etapas fixas: validar os dados, autenticar o pagador, efetuar o pagamento e enviar o recibo. O pagamento pode ser feito por **boleto, Pix ou cartão de crédito**, e cada forma tem a sua lógica. As etapas devem poder ser reordenadas, e uma nova forma de pagamento não deve exigir mudanças no fluxo.

## Solução

Dois padrões trabalham juntos:

**Chain of Responsibility (pacote `transacao_chain`):** cada etapa é um `TransacaoHandler`. `ValidacaoDadosTransacao` e `AutenticacaoUsuario` interrompem a cadeia se algo falhar; `ProcessamentoPagamento` paga e repassa; `EnvioRecibo` é o último elo.

**Strategy (pacote `pagamento_strategy`):** a forma de pagamento é uma `FormaDePagamento` (`pagar(transacao)`), com as estratégias `Boleto`, `Pix` e `CartaoDeCredito`. O elo `ProcessamentoPagamento` é o **contexto**: recebe a estratégia no construtor e chama `pagar(...)` sem saber qual é a classe concreta.

O `Main` cria a transação, monta a cadeia e escolhe a estratégia (`new ProcessamentoPagamento(new CartaoDeCredito())`).

## Diagrama de classes

```mermaid
classDiagram
    class Main {
        +main(args : String[]) void$
    }
    class Usuario {
        -username : String
        -senha : String
        -transacoes : List~Transacao~
        +Usuario(username : String, senha : String)
        +addTransacao(trans : Transacao) void
        +toString() String
    }
    class Transacao {
        -pagador : Usuario
        -recebedor : Usuario
        -valor : double
        +Transacao(pagador : Usuario, recebedor : Usuario, valor : double)
    }

    class TransacaoHandler {
        <<abstract>>
        #prox : TransacaoHandler
        +processar(trans : Transacao) void
        +setProx(handler : TransacaoHandler) TransacaoHandler
    }
    class ValidacaoDadosTransacao {
        +processar(trans : Transacao) void
        -transacaoEValida(trans : Transacao) boolean
    }
    class AutenticacaoUsuario {
        +processar(trans : Transacao) void
        -usuarioEstaAutenticado(usuario : Usuario) boolean
    }
    class ProcessamentoPagamento {
        -formaPagamento : FormaDePagamento
        +ProcessamentoPagamento(formaPagamento : FormaDePagamento)
        +processar(trans : Transacao) void
    }
    class EnvioRecibo {
        +processar(trans : Transacao) void
    }

    class FormaDePagamento {
        <<interface>>
        +pagar(trans : Transacao) void
    }
    class Boleto {
        +pagar(trans : Transacao) void
    }
    class Pix {
        +pagar(trans : Transacao) void
    }
    class CartaoDeCredito {
        +pagar(trans : Transacao) void
    }

    Main ..> Transacao : cria
    Main ..> TransacaoHandler : monta a cadeia
    Main ..> CartaoDeCredito : escolhe a estratégia
    Transacao --> "2" Usuario : pagador, recebedor

    TransacaoHandler o--> TransacaoHandler : prox
    TransacaoHandler <|-- ValidacaoDadosTransacao
    TransacaoHandler <|-- AutenticacaoUsuario
    TransacaoHandler <|-- ProcessamentoPagamento
    TransacaoHandler <|-- EnvioRecibo
    TransacaoHandler ..> Transacao : processa

    ProcessamentoPagamento o--> FormaDePagamento : estratégia
    FormaDePagamento <|.. Boleto
    FormaDePagamento <|.. Pix
    FormaDePagamento <|.. CartaoDeCredito
```

Os getters e setters de `Usuario` e `Transacao` não aparecem no diagrama.

Cadeia montada no `Main`:

```mermaid
flowchart LR
    ValidacaoDadosTransacao --> AutenticacaoUsuario --> P["ProcessamentoPagamento<br/>(CartaoDeCredito)"] --> EnvioRecibo
```

## Participantes

| Padrão | Papel | Classe |
|---|---|---|
| Strategy | Context | `ProcessamentoPagamento` |
| Strategy | Strategy | `FormaDePagamento` |
| Strategy | ConcreteStrategy | `Boleto`, `Pix`, `CartaoDeCredito` |
| Chain | Handler | `TransacaoHandler` |
| Chain | ConcreteHandler | `ValidacaoDadosTransacao`, `AutenticacaoUsuario`, `ProcessamentoPagamento`, `EnvioRecibo` |
| Ambos | Client | `Main` |

## Saída esperada

```text
Transação validada de melquisedeque para Ludmilla
Usuario está autenticado
Pagamento realizado com cartao de credito do valor: 300.0
Recibo enviado para o usuário
```

> `Usuario.addTransacao` lança `NullPointerException` se for chamado, porque a lista `transacoes` não é inicializada. Hoje o método não é usado.

## Organização das pastas

```text
src/pps/
├── Main.java
├── Transacao.java
├── Usuario.java
├── pagamento_strategy/
│   ├── FormaDePagamento.java
│   ├── Boleto.java
│   ├── CartaoDeCredito.java
│   └── Pix.java
└── transacao_chain/
    ├── TransacaoHandler.java
    ├── ValidacaoDadosTransacao.java
    ├── AutenticacaoUsuario.java
    ├── ProcessamentoPagamento.java
    └── EnvioRecibo.java
```

Explicação geral dos padrões: [Strategy](../README.md) e [Chain of Responsibility](../../Chain_of_Responsibility/README.md).
