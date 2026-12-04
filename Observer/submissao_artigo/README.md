# Submissão de artigos

**Padrão:** Observer (comportamental)

## Problema

Um sistema de eventos científicos recebe a submissão de artigos. A cada submissão, outros serviços precisam reagir: o autor deve receber um **e-mail** de confirmação e os **indicadores** (total de artigos e artigos por tópico) devem ser atualizados. A submissão não deve chamar cada serviço diretamente, e novos serviços devem poder ser adicionados depois.

## Solução

`SubmissaoArtigo` é o **publicador**: guarda uma lista de `ObservadorSubmissao` e, em `submeter(artigo)`, notifica todos chamando `atualizar(artigo)`.

Os serviços são **observadores**:

- `ServicoEmail` monta a mensagem de agradecimento para o e-mail do autor.
- `ServicoEstatisticas` conta o total de artigos e o total por tópico.

O `App` cria o publicador e os serviços, inscreve os serviços e submete três artigos. Para adicionar um novo serviço (um log, por exemplo), basta criar outra classe que implemente `ObservadorSubmissao` e inscrevê-la.

## Diagrama de classes

```mermaid
classDiagram
    class App {
        +main(args : String[]) void$
    }
    class SubmissaoArtigo {
        -observadores : List~ObservadorSubmissao~
        +adicionarObservador(o : ObservadorSubmissao) void
        +removerObservador(o : ObservadorSubmissao) void
        +submeter(artigo : Artigo) void
        -notificarObservadores(artigo : Artigo) void
    }
    class ObservadorSubmissao {
        <<interface>>
        +atualizar(artigo : Artigo) void
    }
    class ServicoEmail {
        +atualizar(artigo : Artigo) void
    }
    class ServicoEstatisticas {
        -totalArtigos : int
        -artigosPorTopico : Map~String, Integer~
        +atualizar(artigo : Artigo) void
        +getTotalArtigos() int
        +getTotalPorTopico(topico : String) int
    }
    class Artigo {
        -titulo : String
        -autor : String
        -email : String
        -topico : String
        +Artigo(titulo : String, autor : String, email : String, topico : String)
    }

    App ..> SubmissaoArtigo : cria
    App ..> ServicoEmail : cria
    App ..> ServicoEstatisticas : cria
    App ..> Artigo : cria
    SubmissaoArtigo o--> "0..*" ObservadorSubmissao : observadores
    ObservadorSubmissao <|.. ServicoEmail
    ObservadorSubmissao <|.. ServicoEstatisticas
    SubmissaoArtigo ..> Artigo : recebe
    ObservadorSubmissao ..> Artigo : usa
```

Os getters de `Artigo` não aparecem no diagrama. A versão completa está em [diagrama.md](diagrama.md).

## Participantes

| Papel | Classe |
|---|---|
| Publisher (Subject) | `SubmissaoArtigo` |
| Subscriber (Observer) | `ObservadorSubmissao` |
| ConcreteSubscriber | `ServicoEmail`, `ServicoEstatisticas` |
| Dado do evento | `Artigo` |
| Client | `App` |

## Organização das pastas

```text
src/pps/
├── App.java
├── Artigo.java
├── ObservadorSubmissao.java
├── ServicoEmail.java
├── ServicoEstatisticas.java
└── SubmissaoArtigo.java
```

Explicação geral do padrão: [../README.md](../README.md).
