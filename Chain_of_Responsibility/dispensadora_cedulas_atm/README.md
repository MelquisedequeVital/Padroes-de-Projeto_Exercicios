# Dispensadora de cédulas (ATM)

**Padrão:** Chain of Responsibility (comportamental)

## Problema

Um caixa eletrônico precisa entregar um valor de saque usando a menor quantidade de cédulas de R$ 50, R$ 20 e R$ 10. O valor deve ser múltiplo de 10. Escrever tudo em um único método com vários `if` dificultaria incluir ou remover tipos de cédula.

## Solução

Cada tipo de cédula é um elo da cadeia (`Cedula`). Ao receber um valor, o elo:

1. entrega quantas cédulas do seu valor couberem (`valor / this.valor`);
2. se sobrar resto, passa o resto para a próxima cédula da cadeia.

O `ATM` valida se o valor é múltiplo de 10 e entrega o pedido ao primeiro elo. O `App` monta a cadeia na ordem 50 → 20 → 10.

Aqui não há subclasses: os handlers concretos são **instâncias** de `Cedula` com valores diferentes. Para incluir a nota de R$ 100, basta pôr `new Cedula(100)` no começo da cadeia.

## Diagrama de classes

```mermaid
classDiagram
    class App {
        +main(args : String[]) void$
    }
    class ATM {
        -cedulas : Cedula
        +ATM()
        +setCedulas(cedula : Cedula) void
        +retirarDinheiro(valor : double) void
    }
    class Cedula {
        #prox : Cedula
        -valor : int
        +Cedula(valor : int)
        +setProx(cedula : Cedula) Cedula
        +dispensarCedula(valor : double) void
        -dispensarProximaCedula(valor : double) void
    }

    App ..> ATM : cria
    App ..> Cedula : cria a cadeia
    ATM o--> Cedula : primeiro elo
    Cedula o--> Cedula : prox
```

Cadeia montada no `App`:

```mermaid
flowchart LR
    ATM --> C50["Cedula(50)"] --> C20["Cedula(20)"] --> C10["Cedula(10)"]
```

## Participantes

| Papel | Classe |
|---|---|
| Handler | `Cedula` |
| ConcreteHandler | instâncias `Cedula(50)`, `Cedula(20)`, `Cedula(10)` |
| Client | `ATM` (envia o pedido) e `App` (monta a cadeia) |

## Saída esperada (saque de R$ 230)

```text
Dispensando 4 cédulas de R$ 50
Dispensando 1 cédulas de R$ 20
Dispensando 1 cédulas de R$ 10
```

> Se o resto for menor que a cédula atual (por exemplo, 10 chegando na de 20), aparece "Dispensando 0 cédulas". Um `if (quociente > 0)` antes do print resolveria.

## Organização das pastas

```text
src/pps/
├── App.java
├── ATM.java
└── cedulas/
    └── Cedula.java
```

Explicação geral do padrão: [../README.md](../README.md).
