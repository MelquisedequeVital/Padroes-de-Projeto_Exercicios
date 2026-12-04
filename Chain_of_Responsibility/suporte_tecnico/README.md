# Suporte técnico

**Padrão:** Chain of Responsibility (comportamental)

## Problema

Uma central de suporte recebe chamados de tipos diferentes (hardware, rede, software). Cada chamado deve ser atendido pela equipe certa, e o que nenhuma equipe especializada atende deve cair no suporte geral de TI. Quem abre o chamado não deve precisar saber qual equipe vai atendê-lo.

## Solução

Cada equipe é um elo da cadeia:

- `SuporteTecnico` é a interface (`responderChamado` e `setProx`).
- `SuporteTecnicoHandler` é a classe abstrata base: guarda o próximo elo e, por padrão, repassa o chamado.
- `SuporteHardware`, `SuporteRede` e `SuporteSoftware` atendem e **param a cadeia** quando o chamado é do seu tipo. Se não for, chamam `super.responderChamado(...)` para repassar.
- `SuporteTI` é o último elo e atende qualquer chamado que chegar até ele.

O `Main` monta a cadeia e envia quatro chamados para o primeiro elo.

## Diagrama de classes

```mermaid
classDiagram
    class Main {
        +main(args : String[]) void$
    }
    class SuporteTecnico {
        <<interface>>
        +responderChamado(chamado : Chamado) void
        +setProx(sup : SuporteTecnico) SuporteTecnico
    }
    class SuporteTecnicoHandler {
        <<abstract>>
        #prox : SuporteTecnico
        +responderChamado(chamado : Chamado) void
        +setProx(sup : SuporteTecnico) SuporteTecnico
    }
    class SuporteHardware {
        +responderChamado(cham : Chamado) void
    }
    class SuporteRede {
        +responderChamado(cham : Chamado) void
    }
    class SuporteSoftware {
        +responderChamado(cham : Chamado) void
    }
    class SuporteTI {
        +responderChamado(cham : Chamado) void
    }
    class Chamado {
        -problema : String
        -suporte : String
        +Chamado(problema : String, suporte : String)
        +getProblema() String
        +getSuporte() String
    }

    Main ..> Chamado : cria
    Main ..> SuporteTecnico : monta a cadeia
    SuporteTecnico <|.. SuporteTecnicoHandler
    SuporteTecnicoHandler o--> SuporteTecnico : prox
    SuporteTecnicoHandler <|-- SuporteHardware
    SuporteTecnicoHandler <|-- SuporteRede
    SuporteTecnicoHandler <|-- SuporteSoftware
    SuporteTecnicoHandler <|-- SuporteTI
    SuporteTecnico ..> Chamado : atende
```

Cadeia montada no `Main`:

```mermaid
flowchart LR
    SuporteHardware --> SuporteRede --> SuporteSoftware --> SuporteTI
```

## Participantes

| Papel | Classe |
|---|---|
| Handler | `SuporteTecnico` (interface) + `SuporteTecnicoHandler` (base) |
| ConcreteHandler | `SuporteHardware`, `SuporteRede`, `SuporteSoftware`, `SuporteTI` |
| Requisição | `Chamado` |
| Client | `Main` |

## Resultado esperado

| Chamado | Tipo | Atendido por |
|---|---|---|
| PC não liga | hardware | `SuporteHardware` |
| Internet caiu | rede | `SuporteRede` |
| Aplicação fora do ar | software | `SuporteSoftware` |
| O datacenter tá pegando fogo | bombeiros | `SuporteTI` (nenhum especialista atendeu) |

## Organização das pastas

```text
src/chain/
├── Main.java
├── Chamado.java
└── suporte/
    ├── SuporteTecnico.java
    ├── SuporteTecnicoHandler.java
    ├── SuporteHardware.java
    ├── SuporteRede.java
    ├── SuporteSoftware.java
    └── SuporteTI.java
```

Explicação geral do padrão: [../README.md](../README.md).
