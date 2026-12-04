# Observer

**Categoria:** comportamental

## O que é

O Observer define um **mecanismo de assinatura**: vários objetos (os **observadores**) se inscrevem em outro objeto (o **publicador** ou **sujeito**) e são avisados automaticamente quando algo acontece com ele.

O publicador guarda uma lista de assinantes e, a cada evento, chama um método de notificação em cada um. Ele só conhece a interface do observador, então qualquer classe pode se inscrever, e assinantes podem entrar e sair em tempo de execução.

## Quando usar

- Quando a mudança em um objeto precisa ser refletida em outros, e não se sabe de antemão quais nem quantos são.
- Quando vários serviços reagem ao mesmo evento (enviar e-mail, atualizar estatísticas, gravar log...).
- Quando se quer evitar que o objeto principal chame cada serviço diretamente (acoplamento forte).

## Participantes

- **Publisher (Subject):** guarda a lista de assinantes, tem métodos para inscrever e remover, e notifica todos quando um evento acontece.
- **Subscriber (Observer):** interface com o método de notificação (`atualizar(...)`).
- **ConcreteSubscriber:** reage à notificação do seu jeito.
- **Client:** cria o publicador e os assinantes e faz as inscrições.

## UML

```mermaid
classDiagram
    class Client
    class Publisher {
        -assinantes : List~Subscriber~
        -estadoPrincipal
        +inscrever(s : Subscriber)
        +desinscrever(s : Subscriber)
        +notificarAssinantes()
        +regraDeNegocio()
    }
    class Subscriber {
        <<interface>>
        +atualizar(contexto)
    }
    class ConcreteSubscriberA {
        +atualizar(contexto)
    }
    class ConcreteSubscriberB {
        +atualizar(contexto)
    }

    Client ..> Publisher : cria
    Client ..> ConcreteSubscriberA : cria e inscreve
    Publisher o--> "0..*" Subscriber : assinantes
    Subscriber <|.. ConcreteSubscriberA
    Subscriber <|.. ConcreteSubscriberB
```

Ao acontecer o evento, o publicador percorre a lista:

```java
for (Subscriber s : assinantes) {
    s.atualizar(contexto);
}
```

O `contexto` pode ser o próprio dado do evento (modelo *push*, como no exercício desta pasta) ou o próprio publicador, para o assinante buscar o que precisar (modelo *pull*).

## Vantagens e desvantagens

| Vantagens | Desvantagens |
|---|---|
| Novos assinantes entram sem mudar o publicador (Aberto/Fechado) | A ordem de notificação não é garantida |
| Publicador e assinantes ficam pouco acoplados | Assinantes esquecidos na lista podem causar vazamento de memória ou avisos indesejados |
| As inscrições podem mudar em tempo de execução | Uma cadeia de notificações pode ficar difícil de acompanhar |

## Exercícios desta pasta

| Exercício | Publisher | Observer | Observadores concretos | Dado do evento |
|---|---|---|---|---|
| [submissao_artigo](submissao_artigo) | `SubmissaoArtigo` | `ObservadorSubmissao` | `ServicoEmail`, `ServicoEstatisticas` | `Artigo` |

## Referência

[Observer, Refactoring Guru](https://refactoring.guru/pt-br/design-patterns/observer)
