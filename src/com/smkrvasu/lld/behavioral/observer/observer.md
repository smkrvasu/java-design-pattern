```mermaid
classDiagram
    direction LR

    class Subject {
        <<interface>>
        +registerObserver(Observer o)
        +notifyObservers(String post)
    }
    class User {
        -String name
        -List<Observer> followers
        +User(String name)
        +registerObserver(Observer o)
        +notifyObservers(String post)
        +postUpdate(String post)
    }
    Subject <|.. User
    class Observer {
        <<interface>>
        +update(String user, String post)
    }
    class EmailAlert {
        -String followerName
        +EmailAlert(String followerName)
        +update(String user, String post)
    }
    Observer <|.. EmailAlert
```