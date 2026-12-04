# Diagrama de classes: Observer

```mermaid
classDiagram
    direction TB

    class App {
        +main(args: String[])$ void
    }

    class SubmissaoArtigo {
        -observadores: List~ObservadorSubmissao~
        +adicionarObservador(o: ObservadorSubmissao) void
        +removerObservador(o: ObservadorSubmissao) void
        +submeter(artigo: Artigo) void
        -notificarObservadores(artigo: Artigo) void
    }

    class ObservadorSubmissao {
        <<interface>>
        +atualizar(artigo: Artigo) void
    }

    class ServicoEmail {
        +atualizar(artigo: Artigo) void
    }

    class ServicoEstatisticas {
        -totalArtigos: int
        -artigosPorTopico: Map~String, Integer~
        +atualizar(artigo: Artigo) void
        +getTotalArtigos() int
        +getTotalPorTopico(topico: String) int
    }

    class Artigo {
        -titulo: String
        -autor: String
        -email: String
        -topico: String
        +Artigo(titulo: String, autor: String, email: String, topico: String)
        +getTitulo() String
        +getAutor() String
        +getEmail() String
        +getTopico() String
    }

    SubmissaoArtigo o--> "0..*" ObservadorSubmissao : observadores
    ObservadorSubmissao <|.. ServicoEmail
    ObservadorSubmissao <|.. ServicoEstatisticas
    SubmissaoArtigo ..> Artigo : recebe
    ObservadorSubmissao ..> Artigo : usa
    App ..> SubmissaoArtigo : usa
    App ..> ServicoEmail : cria
    App ..> ServicoEstatisticas : cria
    App ..> Artigo : cria
```
