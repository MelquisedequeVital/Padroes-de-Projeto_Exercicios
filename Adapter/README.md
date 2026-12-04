# Adapter

**Categoria:** estrutural

## O que é

O Adapter permite que **objetos com interfaces incompatíveis trabalhem juntos**.

O adaptador é um objeto intermediário: ele implementa a interface que o cliente espera e, por dentro, converte cada chamada para o formato que o objeto existente (o **adaptado**) entende. O cliente não sabe que está falando com um adaptador, e o código do adaptado não precisa mudar.

É a mesma ideia de um adaptador de tomada: o aparelho e a tomada continuam iguais, só a peça do meio traduz um formato para o outro.

## Quando usar

- Quando você quer usar uma classe existente (de uma biblioteca, de um fornecedor, de um sistema legado), mas a interface dela não combina com o resto do código.
- Quando o código dessa classe não pode ou não deve ser alterado.
- Quando é preciso trocar ou somar fornecedores (vários gateways de pagamento, por exemplo) sem mudar o código que os usa.

## Participantes

- **Client:** contém a regra de negócio e só conhece a interface `Target`.
- **Target (Client Interface):** a interface que o cliente espera.
- **Adaptee (Service):** a classe existente, útil mas com uma interface incompatível.
- **Adapter:** implementa `Target`, guarda uma referência para o `Adaptee` e traduz as chamadas.

## UML

Versão **de objeto** (por composição), a mais usada em Java:

```mermaid
classDiagram
    class Client
    class Target {
        <<interface>>
        +metodo(dados)
    }
    class Adapter {
        -adaptado : Adaptee
        +metodo(dados)
    }
    class Adaptee {
        +metodoEspecifico(dadosEspecificos)
    }

    Client --> Target
    Target <|.. Adapter
    Adapter o--> Adaptee : traduz para
```

Dentro do adaptador, a chamada é convertida:

```java
public void metodo(Dados dados) {
    DadosEspecificos convertidos = converter(dados);
    adaptado.metodoEspecifico(convertidos);
}
```

Existe também o **adapter de classe**, que herda do `Adaptee` e implementa o `Target` ao mesmo tempo. Ele depende de herança múltipla, por isso é pouco usado em Java.

## Vantagens e desvantagens

| Vantagens | Desvantagens |
|---|---|
| Separa a conversão de interfaces da regra de negócio (responsabilidade única) | Aumenta o número de classes e interfaces |
| Novos adaptadores entram sem mudar o cliente (Aberto/Fechado) | Às vezes é mais simples mudar a própria classe, quando isso é possível |
| Reaproveita código que não pode ser alterado | |

## Adapter x Decorator x Proxy

Os três "envolvem" outro objeto, mas com intenções diferentes:

- **Adapter:** muda a interface do objeto.
- **Decorator:** mantém a interface e acrescenta comportamento.
- **Proxy:** mantém a interface e controla o acesso ao objeto.

## Exercícios desta pasta

| Exercício | Client | Target | Adapter | Adaptee |
|---|---|---|---|---|
| [integrando_apis_pagamento](integrando_apis_pagamento) | `SistemaPagamento` | `ProvedorPagamento` | `StripeAdapter` | `StripeAPI` |

## Referência

[Adapter, Refactoring Guru](https://refactoring.guru/pt-br/design-patterns/adapter)
