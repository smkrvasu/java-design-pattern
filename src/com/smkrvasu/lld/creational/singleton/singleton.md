```mermaid
classDiagram
    direction LR

    class ConfigurationManager {
        -volatile instance: ConfigurationManager
        -ConfigurationManager()
        +getInstance() ConfigurationManager
    }
```

```mermaid
sequenceDiagram
    autonumber
    participant T1 as Thread-1
    participant T2 as Thread-2
    participant Manager as ConfigurationManager
    Note over T1, T2: both threads call getInstance() around same time
    T1 ->> Manager: getInstance()
    activate Manager
    Note right of Manager: instance == null? yes
    Manager ->> Manager: instance = new ConfigurationManager()
    deactivate Manager
    Manager -->> T1: return instance
    T2 ->> Manager: getInstance()
    activate Manager
    Note right of Manager: instance == null? no
    deactivate Manager
    Manager -->> T2: return instance
    Note over T1, T2: Both received the same singleton instance
```