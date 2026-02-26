```mermaid
classDiagram
    direction LR

    class Prototype~T~ {
        <<interface>>
        +clone() T
    }

    class EmailTemplate {
        -subject: String
        -body: String
        -attachments: List~String~
        +EmailTemplate(subject: String, body: String, attachments: List~String~)
        +clone() EmailTemplate
    }

    Prototype <|-- EmailTemplate
```

```mermaid
sequenceDiagram
    autonumber
    actor Client
    participant Master as EmailTemplate (master)
    participant User as EmailTemplate (clone: User)
    Note over Client, Master: Master template ready (subject, body, lists)
%% ---- Clone for User ----
    Client ->> Master: copy()
    activate Master
    Note right of Master: Deep copy:attachements -> new List-->>Client: EmailTemplate(copy)
    Master -->> Client: EmailTemplate(copy)
    deactivate Master
    Client ->> User: assign returned copy
    Note over Client, User: Personalize
    Client ->> User: attachments.add("welcome.png")
    User -->> Client: Subject + Body (User Welcome)
    Note over Master, User: No shared ref
```