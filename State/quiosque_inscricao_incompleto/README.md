# Quiosque de inscrição em minicursos (incompleto)

**Padrão:** State (comportamental)

> **Exercício incompleto.** Só a estrutura foi criada: a classe base dos estados, o primeiro estado (`EmEspera`, ainda vazio), o `Quiosque` sem métodos e o `Main` com um "Hello, World!". O texto abaixo descreve a solução planejada a partir dessa estrutura.

## Problema

Um quiosque de autoatendimento faz a inscrição de alunos em minicursos. O atendimento segue uma ordem: o aluno se identifica pela matrícula, escolhe um minicurso com vaga, paga com cartão e recebe um ticket. Cada ação só é válida em uma etapa; fora dela, o quiosque deve avisar que a ação é inválida.

## Solução planejada

O `Quiosque` (contexto) guarda o estado atual, a matrícula, o minicurso escolhido e o catálogo de minicursos. Cada ação é delegada ao estado atual.

A classe abstrata `EstadoQuiosque` já implementa as quatro ações com a mensagem "Ação inválida...". Cada estado concreto sobrescreve só a ação que vale na sua etapa e faz a transição:

| Estado | Ação válida | Próximo estado |
|---|---|---|
| `EmEspera` (criado, vazio) | `identificarAluno` | selecionando minicurso |
| selecionando minicurso (a criar) | `selecionarMinicurso` | aguardando pagamento |
| aguardando pagamento (a criar) | `pagarComCartao` | aprovado: emitindo ticket / recusado: continua |
| emitindo ticket (a criar) | `emitirTicket` | `EmEspera` |

## Diagrama de classes (estado atual do código + planejado)

```mermaid
classDiagram
    class Main {
        +main(args : String[]) void$
    }
    class Quiosque {
        -estadoAtual : EstadoQuiosque
        -matriculaAluno : String
        -minicursoSelecionado : Minicurso
        -minicursos : Map~String, Minicurso~
    }
    class EstadoQuiosque {
        <<abstract>>
        +identificarAluno(q : Quiosque, mat : String) void
        +selecionarMinicurso(q : Quiosque, minicurso : String) void
        +pagarComCartao(q : Quiosque, cartao : String, aprovado : boolean) void
        +emitirTicket(q : Quiosque) void
    }
    class EmEspera {
        +identificarAluno(q : Quiosque, matricula : String) void
    }
    class Minicurso {
        -nome : String
        -preco : double
        -vagas : int
        +temVaga() boolean
        +decrementarVaga() void
    }
    class SelecionandoMinicurso {
        <<planejado>>
    }
    class AguardandoPagamento {
        <<planejado>>
    }
    class EmitindoTicket {
        <<planejado>>
    }

    Quiosque o--> EstadoQuiosque : estado atual
    Quiosque o--> "0..*" Minicurso : minicursos
    EstadoQuiosque <|-- EmEspera
    EstadoQuiosque <|-- SelecionandoMinicurso
    EstadoQuiosque <|-- AguardandoPagamento
    EstadoQuiosque <|-- EmitindoTicket
    EstadoQuiosque ..> Quiosque : muda o estado
```

As classes marcadas como `<<planejado>>` ainda não existem; os nomes são sugestões.

## Diagrama de estados (planejado)

```mermaid
stateDiagram-v2
    [*] --> EmEspera
    EmEspera --> SelecionandoMinicurso : identificarAluno(matrícula válida)
    SelecionandoMinicurso --> AguardandoPagamento : selecionarMinicurso(com vaga)
    AguardandoPagamento --> EmitindoTicket : pagarComCartao(aprovado)
    AguardandoPagamento --> AguardandoPagamento : pagarComCartao(recusado)
    EmitindoTicket --> EmEspera : emitirTicket()
```

## Participantes

| Papel | Classe |
|---|---|
| Context | `Quiosque` |
| State | `EstadoQuiosque` |
| ConcreteState | `EmEspera` (os demais faltam) |
| Client | `Main` |

## O que falta

1. Em `Quiosque`: construtor (estado inicial `EmEspera`), `setEstado(...)`, getters/setters de matrícula e minicurso, e os métodos públicos que delegam ao estado.
2. Em `EmEspera.identificarAluno`: guardar a matrícula e mudar para o próximo estado (o `if` já existe, mas está vazio).
3. Criar os outros três estados.
4. Montar o cenário de teste no `Main`.

## Organização das pastas

```text
src/state/
├── Main.java
├── Minicurso.java
├── Quiosque.java
└── estados/
    ├── EstadoQuiosque.java
    └── EmEspera.java
```

Explicação geral do padrão: [../README.md](../README.md).
