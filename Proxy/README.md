# Proxy

**Categoria:** estrutural

## O que é

O Proxy fornece um **substituto** para outro objeto. O proxy tem a mesma interface do objeto real, então o cliente o usa sem perceber a diferença, mas ele **controla o acesso** ao objeto real: pode fazer algo antes ou depois de repassar a chamada, ou até decidir não repassar.

## Quando usar

Os usos mais comuns, segundo o Refactoring Guru:

- **Proxy virtual:** adia a criação de um objeto pesado até ele ser realmente necessário.
- **Proxy de proteção:** só deixa certos clientes ou certos pedidos chegarem ao objeto real.
- **Proxy remoto:** representa um objeto que está em outro servidor e cuida da comunicação de rede.
- **Proxy de log:** registra as chamadas feitas ao objeto real.
- **Proxy de cache:** guarda resultados para não repetir chamadas caras.
- **Referência inteligente:** controla quantos clientes usam o objeto e o libera quando ninguém mais usa.

## Participantes

- **ServiceInterface (Subject):** a interface comum ao serviço real e ao proxy.
- **Service (RealSubject):** a classe que faz o trabalho de verdade.
- **Proxy:** implementa a mesma interface, guarda uma referência para o serviço real e decide como e quando repassar as chamadas.
- **Client:** trabalha só com a interface, então aceita tanto o serviço quanto o proxy.

## UML

```mermaid
classDiagram
    class Client
    class ServiceInterface {
        <<interface>>
        +operacao()
    }
    class Service {
        +operacao()
    }
    class Proxy {
        -servicoReal : Service
        +Proxy(s : Service)
        +verificarAcesso() boolean
        +operacao()
    }

    Client --> ServiceInterface
    ServiceInterface <|.. Service
    ServiceInterface <|.. Proxy
    Proxy o--> Service : repassa a chamada
```

Dentro do proxy:

```java
public void operacao() {
    if (verificarAcesso()) {
        servicoReal.operacao();
        // algo depois da chamada (log, cache, filtro...)
    }
}
```

## Vantagens e desvantagens

| Vantagens | Desvantagens |
|---|---|
| Controla o objeto real sem o cliente saber | Aumenta o número de classes |
| Pode gerenciar o ciclo de vida do objeto real | A resposta pode demorar mais por causa da camada extra |
| Funciona mesmo se o objeto real ainda não existir ou não estiver disponível | |
| Novos proxies entram sem mudar o serviço nem o cliente (Aberto/Fechado) | |

## Proxy x Decorator

Os dois têm a mesma estrutura (envolvem um objeto com a mesma interface). A diferença está na intenção:

- O **Proxy** controla o acesso e normalmente cria ou gerencia o objeto real sozinho.
- O **Decorator** acrescenta comportamento, e quem monta a pilha de decoradores é o cliente.

## Exercícios desta pasta

| Exercício | Interface | Serviço real | Proxy | Tipo de proxy |
|---|---|---|---|---|
| [chat_llm](chat_llm) | `LLM` | `LLMReal` | `LLMProxy` | Proteção: filtra respostas que violam regras |

## Referência

[Proxy, Refactoring Guru](https://refactoring.guru/pt-br/design-patterns/proxy)
