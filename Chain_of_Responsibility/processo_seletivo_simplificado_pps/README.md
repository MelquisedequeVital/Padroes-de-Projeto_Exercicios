# Processo seletivo simplificado

**Padrão:** Chain of Responsibility (comportamental)

## Problema

Em um processo seletivo para professor, a nota final é a soma da nota de desempenho com a pontuação de títulos. Só quem tem desempenho **≥ 70** segue para a análise de títulos, e a pontuação de títulos é limitada a **75 pontos**. A pontuação vem de três critérios:

| Critério | Pontos |
|---|---|
| Titulação | doutor 25, mestre 18, especialista 10 |
| Experiência de ensino | IF 12, superior 7, médio 6 |
| Gestão acadêmica | direção 15, coordenação 10 |

## Solução

Cada critério é um elo da cadeia, subclasse de `Prova`. O método `avaliar(candidato, pontosTitulo)` recebe a pontuação acumulada até ali, soma os seus pontos e chama o próximo com `chamarProximo(...)`. O último elo devolve o total.

- `Desempenho` é o primeiro elo: se a nota for menor que 70, devolve 0 e **interrompe a cadeia**.
- `Titulo`, `ExpEnsino` e `GestaoAcademica` somam os seus pontos e repassam.

O `Main` monta a cadeia, aplica o limite de 75 e soma a nota de desempenho.

## Diagrama de classes

```mermaid
classDiagram
    class Main {
        +main(args : String[]) void$
    }
    class Prova {
        <<abstract>>
        +prox : Prova
        +avaliar(cand : Candidato, pontosTitulo : int) int*
        +chamarProximo(cand : Candidato, pontosTitulo : int) int
        +setProx(prox : Prova) Prova
    }
    class Desempenho {
        +avaliar(cand : Candidato, pontosTitulo : int) int
    }
    class Titulo {
        +avaliar(cand : Candidato, pontosTitulo : int) int
    }
    class ExpEnsino {
        +avaliar(cand : Candidato, pontosTitulo : int) int
    }
    class GestaoAcademica {
        +avaliar(cand : Candidato, pontosTitulo : int) int
    }
    class Candidato {
        +nome : String
        +titulo : String
        +expEnsino : String
        +gestaoAcad : String
        +notaDesempenho : int
        +Candidato(nome, titulo, expEnsino, gestaoAcad, notaDesempenho)
    }

    Main ..> Candidato : cria
    Main ..> Prova : monta a cadeia
    Prova o--> Prova : prox
    Prova <|-- Desempenho
    Prova <|-- Titulo
    Prova <|-- ExpEnsino
    Prova <|-- GestaoAcademica
    Prova ..> Candidato : avalia
```

Os getters e setters de `Candidato` não aparecem no diagrama.

Cadeia montada no `Main`:

```mermaid
flowchart LR
    Desempenho -->|"nota ≥ 70"| Titulo --> ExpEnsino --> GestaoAcademica
    Desempenho -->|"nota < 70"| Zero["retorna 0"]
```

## Participantes

| Papel | Classe |
|---|---|
| Handler | `Prova` |
| ConcreteHandler | `Desempenho`, `Titulo`, `ExpEnsino`, `GestaoAcademica` |
| Requisição | `Candidato` (+ pontuação acumulada) |
| Client | `Main` |

## Saída esperada

Candidato mestre, com experiência no IF, coordenação e desempenho 80: títulos = 18 + 12 + 10 = 40.

```text
Nota Final: 120
```

## Organização das pastas

```text
src/chain/
├── Main.java
├── Candidato.java
└── prova/
    ├── Prova.java
    ├── Desempenho.java
    ├── Titulo.java
    ├── ExpEnsino.java
    └── GestaoAcademica.java
```

Explicação geral do padrão: [../README.md](../README.md).
