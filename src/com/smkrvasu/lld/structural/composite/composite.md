```mermaid
classDiagram
    direction LR

    class TravelComponent {
        <<iterface>>
        +showDetails();
    }
    class Service {
        -String name
        -double price
        +Service(String name, double price)
        +showDetails();
    }
    class TravelPackage {
        -String name
        -List<TravelComponent> components
        +TravelPackage(String name)
        +addComponent(TravelComponent component)
        +showDetails();
    }
    TravelComponent <|-- Service
    TravelComponent <|-- TravelPackage
```