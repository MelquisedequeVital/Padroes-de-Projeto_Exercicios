# Frete, cupom e embalagem com Decorator

**Padrão:** Decorator (estrutural)

## Problema

O preço final de um pedido parte da soma dos produtos do carrinho e pode receber vários ajustes: frete (Sedex ou Uber), cupom de desconto, taxa de embalagem para presente... Os ajustes podem ser combinados em qualquer ordem e quantidade. Criar uma subclasse para cada combinação (`CarrinhoComFreteEDesconto`, `CarrinhoComFreteDescontoEEmbalagem`...) geraria uma explosão de classes.

## Solução

Todos implementam a interface `Pedido` (`calcularPrecoFinal()`):

- `Carrinho` é o componente original: soma os preços dos produtos.
- `AjustePedido` é o decorador base: guarda outro `Pedido` e repassa a chamada.
- `CupomDesconto` tira uma porcentagem do valor acumulado.
- `TaxaEmbalagem` soma um valor fixo.
- `CalculadoraFrete` é um decorador abstrato que soma `calcularValorFrete()`. `SedexFrete` e `UberFrete` definem o valor.

Cada decorador chama `super.calcularPrecoFinal()` (que repassa ao pedido envolvido) e ajusta o resultado. O `Main` empilha os decoradores um a um.

## Diagrama de classes

```mermaid
classDiagram
    class Main {
        +main(args : String[]) void$
    }
    class Pedido {
        <<interface>>
        +calcularPrecoFinal() double
    }
    class Carrinho {
        -itens : List~Produto~
        +Carrinho(itens : List~Produto~)
        +adicionarProduto(produto : Produto) void
        +getItens() List~Produto~
        +calcularPrecoFinal() double
    }
    class Produto {
        -id : String
        -nome : String
        -preco : double
        +Produto(id : String, nome : String, preco : double)
    }
    class AjustePedido {
        -pedido : Pedido
        +AjustePedido(pedido : Pedido)
        +calcularPrecoFinal() double
    }
    class CupomDesconto {
        -porcentagem : double
        +CupomDesconto(pedido : Pedido, porcentagem : double)
        +calcularPrecoFinal() double
    }
    class TaxaEmbalagem {
        -valorAdicional : double
        +TaxaEmbalagem(pedido : Pedido, valorAdicional : double)
        +calcularPrecoFinal() double
    }
    class CalculadoraFrete {
        <<abstract>>
        +CalculadoraFrete(pedido : Pedido)
        +calcularValorFrete() double*
        +calcularPrecoFinal() double
    }
    class SedexFrete {
        -valorFixo : double
        +SedexFrete(pedido : Pedido, valorFixo : double)
        +calcularValorFrete() double
    }
    class UberFrete {
        -taxaBase : double
        +UberFrete(pedido : Pedido, taxaBase : double)
        +UberFrete(pedido : Pedido)
        +calcularValorFrete() double
    }

    Main ..> Carrinho : cria
    Main ..> AjustePedido : empilha decoradores
    Pedido <|.. Carrinho
    Pedido <|.. AjustePedido
    AjustePedido o--> Pedido : envolve
    AjustePedido <|-- CupomDesconto
    AjustePedido <|-- TaxaEmbalagem
    AjustePedido <|-- CalculadoraFrete
    CalculadoraFrete <|-- SedexFrete
    CalculadoraFrete <|-- UberFrete
    Carrinho o--> "0..*" Produto : itens
```

Os getters de `Produto` não aparecem no diagrama. Há também uma versão em imagem: [diagrama de classes/decorator.svg](diagrama%20de%20classes/decorator.svg).

## Participantes

| Papel | Classe |
|---|---|
| Component | `Pedido` |
| ConcreteComponent | `Carrinho` |
| Decorator (base) | `AjustePedido` (e `CalculadoraFrete`, base dos fretes) |
| ConcreteDecorator | `CupomDesconto`, `TaxaEmbalagem`, `SedexFrete`, `UberFrete` |
| Client | `Main` |

## Saída esperada

Pilha montada no `Main`: `TaxaEmbalagem(CupomDesconto(UberFrete(Carrinho)))`.

```text
Subtotal Carrinho: R$ 400.0
Com Frete Uber: R$ 425.0
Com Desconto de 10%: R$ 382.5
Total Final com Embalagem: R$ 397.5
```

A ordem importa: aplicar o cupom antes do frete daria outro total.

## Organização das pastas

```text
src/
├── Main.java
├── decorator/
│   ├── AjustePedido.java
│   ├── CupomDesconto.java
│   ├── TaxaEmbalagem.java
│   └── frete/
│       ├── CalculadoraFrete.java
│       ├── SedexFrete.java
│       └── UberFrete.java
└── model/
    ├── Carrinho.java
    ├── Produto.java
    └── interfaces/
        └── Pedido.java
```

Explicação geral do padrão: [../README.md](../README.md).
