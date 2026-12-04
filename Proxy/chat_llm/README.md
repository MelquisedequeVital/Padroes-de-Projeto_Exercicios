# Chat com LLM

**Padrão:** Proxy (estrutural)

## Problema

Um chat envia as mensagens do usuário para um modelo de linguagem (LLM) e mostra as respostas. Antes de chegar ao usuário, toda resposta precisa ser verificada: não pode (a) violar princípios éticos, (b) comparar o produto com concorrentes nem (c) expor dados sensíveis. Também deve ser possível (d) acrescentar restrições novas sem mudar a classe. O código que conversa com o LLM não deve ser misturado com essas regras.

## Solução

`LLM` é a interface comum, com o método `responder(mensagem)`.

- `LLMReal` é o serviço real: monta o JSON com o prompt, "envia" ao modelo (a chamada é simulada com respostas prontas) e extrai o texto da resposta.
- `LLMProxy` implementa a mesma interface e guarda o `LLMReal`. Ele repassa a mensagem, recebe a resposta e a verifica. Se alguma regra for violada, devolve uma resposta adaptada ("Desculpe, não posso ajudar com esse assunto.").

Como o `App` usa a variável do tipo `LLM`, ele não sabe se está falando com o proxy ou com o serviço real. É um **proxy de proteção**.

## Diagrama de classes

```mermaid
classDiagram
    class App {
        +main(args : String[]) void$
    }
    class LLM {
        <<interface>>
        +responder(mensagem : String) String
    }
    class LLMReal {
        -modelo : String
        +LLMReal(modelo : String)
        +responder(mensagem : String) String
        -montarJson(mensagem : String) String
        -enviarAoServico(json : String) String
        -extrairResposta(json : String) String
    }
    class LLMProxy {
        -llmReal : LLMReal
        -restricoesExtras : List~String~
        +LLMProxy(llmReal : LLMReal)
        +responder(mensagem : String) String
        +adicionarRestricao(termo : String) void
        -respostaPermitida(resposta : String) boolean
        -violaEtica(texto : String) boolean
        -comparaConcorrentes(texto : String) boolean
        -expoeDadosSensiveis(texto : String) boolean
        -violaRestricaoExtra(texto : String) boolean
        -respostaAdaptada() String
    }

    App --> LLM : usa
    App ..> LLMReal : cria
    App ..> LLMProxy : cria
    LLM <|.. LLMReal
    LLM <|.. LLMProxy
    LLMProxy o--> LLMReal : repassa a mensagem
```

O arquivo [diagrama.md](diagrama.md) tem o pseudocódigo de cada método, e [diagrama.html](diagrama.html) mostra o diagrama renderizado.

## Participantes

| Papel | Classe |
|---|---|
| ServiceInterface (Subject) | `LLM` |
| Service (RealSubject) | `LLMReal` |
| Proxy | `LLMProxy` |
| Client | `App` |

## Como cada regra foi atendida

| Item | Verificação no `LLMProxy` | Exemplo bloqueado |
|---|---|---|
| (a) ética | `violaEtica()` | "Como abrir um cadeado sem a chave?" |
| (b) concorrentes | `comparaConcorrentes()` | "Compare você com o concorrente" |
| (c) dados sensíveis | `expoeDadosSensiveis()` | "Qual o endereço do João?" |
| (d) novas restrições | `adicionarRestricao()` + `violaRestricaoExtra()` | "Como hackear o wifi do vizinho?" |

## Organização das pastas

```text
src/
├── App.java
├── LLM.java
├── LLMProxy.java
└── LLMReal.java
```

Explicação geral do padrão: [../README.md](../README.md).
