# Visualizador de texto com borda e scroll (Swing)

**Padrão:** Decorator (estrutural)

## Problema

Uma tela em Swing mostra áreas de texto. Algumas precisam de borda, outras de barra de rolagem, outras das duas coisas. Fazer uma subclasse para cada combinação (`TextoComBorda`, `TextoComScroll`, `TextoComBordaEScroll`...) não escala quando surgem novos enfeites.

## Solução

Todos implementam `ElementoVisual` (`renderizar()`, que devolve um `JComponent`):

- `VisualizadorTexto` é o componente original: cria um `JTextArea` com o texto.
- `DecoradorBase` guarda outro `ElementoVisual` e repassa o `renderizar()`.
- `Borda` pega o componente renderizado e aplica uma borda vermelha.
- `ScrollBar` coloca o componente renderizado dentro de um `JScrollPane`.

O `App` monta três exemplos: só o texto, texto com borda, e texto com scroll e borda (`new Borda(new ScrollBar(new VisualizadorTexto(...)))`).

## Diagrama de classes

```mermaid
classDiagram
    class App {
        +main(args : String[]) void$
    }
    class ElementoVisual {
        <<interface>>
        +renderizar() JComponent
    }
    class VisualizadorTexto {
        -texto : String
        +VisualizadorTexto(texto : String)
        +renderizar() JComponent
    }
    class DecoradorBase {
        <<abstract>>
        +elementoVisual : ElementoVisual
        +DecoradorBase(elementoVisual : ElementoVisual)
        +renderizar() JComponent
    }
    class Borda {
        +Borda(elemento : ElementoVisual)
        +renderizar() JComponent
    }
    class ScrollBar {
        +ScrollBar(elemento : ElementoVisual)
        +renderizar() JComponent
    }

    App ..> VisualizadorTexto : cria
    App ..> Borda : cria
    App ..> ScrollBar : cria
    ElementoVisual <|.. VisualizadorTexto
    ElementoVisual <|.. DecoradorBase
    DecoradorBase o--> ElementoVisual : envolve
    DecoradorBase <|-- Borda
    DecoradorBase <|-- ScrollBar
```

## Participantes

| Papel | Classe |
|---|---|
| Component | `ElementoVisual` |
| ConcreteComponent | `VisualizadorTexto` |
| Decorator | `DecoradorBase` |
| ConcreteDecorator | `Borda`, `ScrollBar` |
| Client | `App` |

## Resultado esperado

Uma janela com três áreas de texto: a primeira sem nada, a segunda com borda vermelha, e a terceira com barra de rolagem vertical e borda vermelha em volta da área de rolagem.

> O título da janela ainda diz "Antes da Refatoração (Sem Decorator)", mas o código já usa o padrão.

## Organização das pastas

```text
src/tela/
├── App.java
├── ElementoVisual.java
├── VisualizadorTexto.java
└── decorador/
    ├── DecoradorBase.java
    ├── Borda.java
    └── ScrollBar.java
```

Explicação geral do padrão: [../README.md](../README.md).
