# Fábrica de notificações

**Padrão:** Simple Factory (criacional)

## Problema

O sistema envia notificações por SMS, push ou e-mail. Se cada parte do código fizer `new SMSNotification()`, `new EmailNotification()` etc., a escolha do tipo fica espalhada, e o código passa a depender de todas as classes concretas.

## Solução

A criação fica concentrada em um único método estático, `NotificationFactory.createNotification(tipo)`. Ele recebe o tipo como texto (`"sms"`, `"push"` ou `"email"`) e devolve o objeto certo, tipado pela interface `Notification`. Quem usa só chama `notifyUser()`, sem conhecer a classe concreta.

```java
Notification n = NotificationFactory.createNotification("email");
n.notifyUser(); // Notificando com Email
```

## Diagrama de classes

```mermaid
classDiagram
    class Client
    class NotificationFactory {
        +createNotification(tipo : String) Notification$
    }
    class Notification {
        <<interface>>
        +notifyUser() void
    }
    class SMSNotification {
        +notifyUser() void
    }
    class PushNotification {
        +notifyUser() void
    }
    class EmailNotification {
        +notifyUser() void
    }

    Client ..> NotificationFactory : pede um tipo
    Client --> Notification : usa
    NotificationFactory ..> SMSNotification : cria
    NotificationFactory ..> PushNotification : cria
    NotificationFactory ..> EmailNotification : cria
    Notification <|.. SMSNotification
    Notification <|.. PushNotification
    Notification <|.. EmailNotification
```

O `Client` não existe no código: o exercício só tem a fábrica e os produtos.

## Participantes

| Papel | Classe |
|---|---|
| Factory | `NotificationFactory` |
| Product | `Notification` |
| ConcreteProduct | `SMSNotification`, `PushNotification`, `EmailNotification` |

## Observações

- Um tipo desconhecido faz a fábrica devolver `null`. Lançar `IllegalArgumentException`, como faz a `ClassificacaoFactory` do exercício da locadora, evita um `NullPointerException` mais adiante.
- Um tipo novo (WhatsApp, por exemplo) obriga a mexer no `switch` da fábrica. É a principal limitação da Simple Factory em relação ao [Factory Method](../../Factory_Method).

## Organização das pastas

```text
simple_factory_notification/
├── NotificationFactory.java
├── EmailNotification.java
├── PushNotification.java
├── SMSNotification.java
└── interfaces/
    └── Notification.java
```

Explicação geral do padrão: [../README.md](../README.md).
