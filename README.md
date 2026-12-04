# Padrões de Projeto

Exercícios da disciplina de Padrões de Projeto, organizados por padrão. Cada pasta de padrão tem um README que explica o padrão e mostra o UML genérico, com base no [Refactoring Guru](https://refactoring.guru/pt-br/design-patterns). Cada exercício tem o seu próprio README com o problema, a solução e o diagrama de classes.

| Padrão | Categoria | Exercícios |
|---|---|---|
| [Chain of Responsibility](Chain_of_Responsibility) | Comportamental | `dispensadora_cedulas_atm`, `processamento_pedidos_ecommerce`, `processo_seletivo_simplificado_pps`, `suporte_tecnico` |
| [Command](Commander) | Comportamental | `gerado_por_ia_commander` |
| [Iterator](Iterator) | Comportamental | `iterador_grafo` |
| [Observer](Observer) | Comportamental | `submissao_artigo` |
| [State](State) | Comportamental | `monitoramento_envio_pedido`, `quiosque_inscricao_incompleto`, `semaforo`, `turing_machine` |
| [Strategy](Strategy) | Comportamental | `processamento_transacoes_pagamento` (+ Chain) |
| [Template Method](Template_Method) | Comportamental | `social_network_template` |
| [Adapter](Adapter) | Estrutural | `integrando_apis_pagamento` |
| [Decorator](Decorator) | Estrutural | `frete_decorator`, `text_decorator` |
| [Proxy](Proxy) | Estrutural | `chat_llm` |
| [Factory Method](Factory_Method) | Criacional | `processamento_transacao_factory` (+ Template Method) |
| [Simple Factory](Simple_Factory) | Criacional | `simple_factory_notification`, `refactoring_example_locadora` |

Quando um exercício usa mais de um padrão, ele fica na pasta do padrão principal, e o README do outro padrão aponta para ele.

Os diagramas estão em [Mermaid](https://mermaid.js.org/), que o GitHub e o VS Code (com a extensão de preview de Markdown com Mermaid) desenham automaticamente.
