```mermaid
classDiagram
    direction LR

    class Notification {
        <<interface>>
        +send(String message) void
    }

    class EmailNotification {
        +send(String message) void
    }

    class SmsNotification {
        +send(String message) void
    }

    class NotificationFactory {
        +getInstance(String type) Notification
    }

    Notification <|-- EmailNotification
    Notification <|-- SmsNotification
    NotificationFactory ..> Notification: create
```

```mermaid
sequenceDiagram
    autonumber
    actor Client
    participant Factory as NotificationFactory
    participant Email as EmailNotification
    participant SMS as SmsNotification
    Note over Client, Factory: create and use Email
    Client ->> Factory: create("Email")
    Factory -->> Client: Notification(EmailNotification)
    Client ->> Email: send("message")
    Email -->> Client: printed output
    Note over Client, Factory: create and use SMS
    Client ->> Factory: create("SMS")
    Factory -->> Client: Notification(SmsNotification)
    Client ->> SMS: send("message")
    SMS -->> Client: printed output
```