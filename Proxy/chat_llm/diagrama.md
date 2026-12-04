# Chat com LLM: diagrama de classes (Proxy)

Padrão usado: **Proxy**.

```mermaid
classDiagram
    class Cliente {
        +main(args String[]) void
    }

    class LLM {
        <<interface>>
        +responder(mensagem String) String
    }

    class LLMReal {
        -modelo String
        +LLMReal(modelo String)
        +responder(mensagem String) String
        -montarJson(mensagem String) String
        -enviarAoServico(json String) String
        -extrairResposta(json String) String
    }

    class LLMProxy {
        -llmReal LLMReal
        -restricoesExtras List
        +LLMProxy(llmReal LLMReal)
        +responder(mensagem String) String
        +adicionarRestricao(termo String) void
        -respostaPermitida(resposta String) boolean
        -violaEtica(resposta String) boolean
        -comparaConcorrentes(resposta String) boolean
        -expoeDadosSensiveis(resposta String) boolean
        -violaRestricaoExtra(resposta String) boolean
        -respostaAdaptada() String
    }

    Cliente --> LLM : usa
    LLM <|.. LLMReal
    LLM <|.. LLMProxy
    LLMProxy o--> LLMReal : llmReal
```

## Notas dos métodos

**`LLMReal.responder(mensagem)`**
```
json = montarJson(mensagem)        // {"model": "llama3.2", "prompt": mensagem}
retorno = enviarAoServico(json)    // {"model": "llama3.2", "response": "..."}
return extrairResposta(retorno)    // só a string da resposta
```

**`LLMProxy.responder(mensagem)`**
```
resposta = llmReal.responder(mensagem)
if (respostaPermitida(resposta)) return resposta
return respostaAdaptada()
```

**`LLMProxy.respostaPermitida(resposta)`**
```
return !violaEtica(resposta)
    && !comparaConcorrentes(resposta)
    && !expoeDadosSensiveis(resposta)
    && !violaRestricaoExtra(resposta)
```

**`Cliente.main()`**
```
LLMReal real = new LLMReal("llama3.2")
LLMProxy proxy = new LLMProxy(real)
proxy.adicionarRestricao("arrombar")   // item (d): restrição nova
LLM chat = proxy
print(chat.responder("Mostre passo a passo a receita de um bolo mesclado"))
```

## Por que Proxy

- `LLMProxy` implementa a mesma interface `LLM` do `LLMReal`, então o cliente não percebe a diferença.
- Toda resposta do LLM passa pelo Proxy antes de chegar ao usuário. Assim, até uma resposta inadequada a um prompt válido é tratada.
- As restrições (a), (b) e (c) são métodos de verificação do Proxy. Para o item (d), novas restrições entram por `adicionarRestricao()`, sem mudar a classe.
- `LLMReal` cuida da conversão do JSON. A lógica é só suposta, como permite o enunciado.
