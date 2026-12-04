# Locadora de automóveis (refatoração)

**Padrão:** Simple Factory (criacional), dentro de um exercício de refatoração com GRASP

## Problema

O código original da locadora calculava o valor da locação e os pontos de fidelidade com um `switch` sobre o código de preço do automóvel (básico, família, luxo), e a classe `Cliente` gerava sozinha o extrato em texto e em HTML. Cada nova categoria ou novo formato de extrato obrigava a mexer nessas classes.

## Solução

A refatoração foi feita em três partes:

1. **Polimorfismo no lugar do `switch`:** cada categoria virou uma subclasse de `Classificacao` (`Basica`, `Familia`, `Luxo`), com o seu próprio cálculo de valor e de pontos. É uma ideia parecida com o [Strategy](../../Strategy).
2. **Simple Factory:** `ClassificacaoFactory.criarClassificacao(codigo)` converte o código (0, 1 ou 2) na classificação certa. O `Automovel` usa a fábrica e não conhece as subclasses. Um código inválido lança `IllegalArgumentException`.
3. **Extrato separado do cliente:** a geração do extrato saiu do `Cliente` e foi para `GeradorExtrato`, com as versões `Extrato` (texto) e `ExtratoHTML`.

| Classificação | Valor da diária | Pontos |
|---|---|---|
| `Basica` | R$ 90 | 1 |
| `Familia` | R$ 130 | 1 |
| `Luxo` | R$ 200 (10% de desconto acima de 4 dias) | 1 + 2 se ficar mais de 2 dias |

## Diagrama de classes

```mermaid
classDiagram
    class Locadora {
        +main(args : String[]) void$
    }
    class Alugavel {
        <<interface>>
        +getDescricao() String
        +getAno() int
        +getValorDaLocacao(diasAlugada : int) double
        +getPontosDeAlugadorFrequente(diasAlugada : int) int
    }
    class Automovel {
        +BASICO : int$
        +FAMILIA : int$
        +LUXO : int$
        -classificacao : Classificacao
        -descricao : String
        -placa : String
        -ano : int
        +Automovel(descricao, ano, placa, codigoDoPreco)
        +setCodigoDoPreco(codigoDoPreco : int) void
        +getValorDaLocacao(diasAlugada : int) double
        +getPontosDeAlugadorFrequente(diasAlugada : int) int
    }
    class ClassificacaoFactory {
        +criarClassificacao(codigo : int) Classificacao$
    }
    class Classificacao {
        <<abstract>>
        +PONTO_SIMPLES : int
        +PONTO_EXTRA : int
        +getCodigoDoPreco() int*
        +getValorDaLocacao(diasAlugado : int) double*
        +getPontosDeAlugadorFrequente(diasAlugado : int) int
    }
    class Basica
    class Familia
    class Luxo {
        +getPontosDeAlugadorFrequente(diasAlugado : int) int
    }
    class Locacao {
        -item : Alugavel
        -diasAlugado : int
        +valorDeUmaLocacao() double
        +getPontosDeAlugadorFrequente() int
    }
    class Cliente {
        -nome : String
        -itensAlugados : List~Locacao~
        +adicionaLocacao(item : Alugavel, dias : int) void
        +getValorTotal() double
        +getPontosTotaisDeAlugadorFrequente() int
    }
    class GeradorExtrato {
        <<abstract>>
        #fimDeLinha : String
        +gerarExtrato(cliente : Cliente) String*
    }
    class Extrato {
        +gerarExtrato(cliente : Cliente) String
    }
    class ExtratoHTML {
        +gerarExtrato(cliente : Cliente) String
    }

    Locadora ..> Cliente : cria
    Locadora ..> Automovel : cria
    Locadora ..> GeradorExtrato : usa
    Alugavel <|.. Automovel
    Automovel o--> Classificacao : classificacao
    Automovel ..> ClassificacaoFactory : criarClassificacao(codigo)
    ClassificacaoFactory ..> Basica : cria
    ClassificacaoFactory ..> Familia : cria
    ClassificacaoFactory ..> Luxo : cria
    Classificacao <|-- Basica
    Classificacao <|-- Familia
    Classificacao <|-- Luxo
    Cliente o--> "0..*" Locacao : itensAlugados
    Locacao --> Alugavel : item
    GeradorExtrato <|-- Extrato
    GeradorExtrato <|-- ExtratoHTML
    GeradorExtrato ..> Cliente : lê
```

O `Cliente` do diagrama é o do pacote `locadora.refactoringExtrato`, usado pelo `Locadora.main`. O pacote `locadora` ainda tem o `Cliente` antigo, que gera os extratos sozinho. Getters simples não aparecem no diagrama.

## Participantes (Simple Factory)

| Papel | Classe |
|---|---|
| Factory | `ClassificacaoFactory` |
| Product | `Classificacao` |
| ConcreteProduct | `Basica`, `Familia`, `Luxo` |
| Client | `Automovel` |

## Organização das pastas

```text
src/
├── Locadora.java
└── locadora/
    ├── Automovel.java
    ├── Cliente.java              (versão antiga)
    ├── Locacao.java
    ├── interfaces/Alugavel.java
    ├── factory/ClassificacaoFactory.java
    ├── classificacao/
    │   ├── Basica.java
    │   ├── Familia.java
    │   ├── Luxo.java
    │   └── abstratas/Classificacao.java
    └── refactoringExtrato/
        ├── Cliente.java
        ├── GeradorExtrato.java
        ├── Extrato.java
        └── ExtratoHTML.java
```

Explicação geral do padrão: [../README.md](../README.md).
