# Publicação em redes sociais

**Padrão:** Template Method (comportamental)

## Problema

Publicar uma mensagem em qualquer rede social segue sempre os mesmos passos: fazer login, enviar a mensagem e fazer logout. O que muda de uma rede para outra é **como** cada passo é feito. Repetir o fluxo inteiro em cada classe duplicaria código e permitiria que uma rede esquecesse um passo.

## Solução

A classe abstrata `SocialNetwork` define o **template method** `post(msg, username, pwd)`:

1. chama `login(...)`;
2. se o login der certo, chama `sendData(msg)` e depois `logout()`;
3. se não, imprime "Credenciais inválidas".

Os três passos são métodos abstratos. `Facebook` e `Twitter` implementam só os passos, nunca a ordem. Para incluir uma nova rede, basta criar outra subclasse.

## Diagrama de classes

```mermaid
classDiagram
    class Main {
        +main(args : String[]) void$
    }
    class SocialNetwork {
        <<abstract>>
        #username : String
        #password : String
        +SocialNetwork(username : String, password : String)
        +post(msg : String, username : String, pwd : String) void
        +login(username : String, password : String) boolean*
        +sendData(data : String) boolean*
        +logout() void*
    }
    class Facebook {
        +Facebook(username : String, password : String)
        +login(username : String, password : String) boolean
        +sendData(msg : String) boolean
        +logout() void
    }
    class Twitter {
        +Twitter(username : String, password : String)
        +login(username : String, password : String) boolean
        +sendData(msg : String) boolean
        +logout() void
    }

    Main ..> SocialNetwork : usa
    Main ..> Twitter : cria
    SocialNetwork <|-- Facebook
    SocialNetwork <|-- Twitter
```

Fluxo do template method:

```mermaid
flowchart TD
    A["post(msg, user, pwd)"] --> B{"login(user, pwd)"}
    B -- true --> C["sendData(msg)"] --> D["logout()"]
    B -- false --> E["Credenciais inválidas"]
```

## Participantes

| Papel | Classe |
|---|---|
| AbstractClass | `SocialNetwork` |
| Template method | `SocialNetwork.post(...)` |
| Passos (operações primitivas) | `login`, `sendData`, `logout` |
| ConcreteClass | `Facebook`, `Twitter` |
| Client | `Main` |

## Saída esperada

O `Main` cria o `Twitter` com a senha `"123"` e tenta postar com `"12"`, então o login falha:

```text
Credenciais inválidas
```

Com a senha certa (`redeSocial.post("Socorro", "mel", "123")`):

```text
Logado no twitter
Mensagem enviada no twitter: Socorro
Deslogado do twitter
```

> Marcar `post` como `final` impediria que uma subclasse mudasse a ordem dos passos.

## Organização das pastas

```text
src/template/
├── Main.java
└── rede_social/
    ├── SocialNetwork.java
    ├── Facebook.java
    └── Twitter.java
```

Explicação geral do padrão: [../README.md](../README.md).
