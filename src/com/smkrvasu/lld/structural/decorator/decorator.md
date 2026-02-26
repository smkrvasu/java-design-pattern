```mermaid
classDiagram
    direction LR

    class Drink {
        <<interface>>
        +getDescription() String
        +getCost() double
    }
    class SimpleCoffee {
        +getDescription() String
        +getCost() double
    }
    class HouseCoffee {
        +getDescription() String
        +getCost() double
    }
    class AddOn {
        <<abstract>>
        #final drink: Drink
        +AddOn(drink: Drink)
        +getDescription() String
        +getCost() double
    }

%% ----- is-a (implements/extends) -----
%% SimpleCoffee is-a Drink
    Drink <|.. SimpleCoffee
%% HouseCoffee is-a Drink
    Drink <|.. HouseCoffee
%% AddOn is-a Drink (decorator behaves like a Drink)
    Drink <|.. AddOn
    class MilkAddOn {
        +MilkAddOn(drink: Drink)
        +getDescription() String
        +getCost() double
    }
    class SugarAddOn {
        +SugarAddOn(drink: Drink)
        +getDescription() String
        +getCost() double
    }
%% Concrete add-ons are-a AddOn
    AddOn <|-- MilkAddOn
    AddOn <|-- SugarAddOn
%% ----- has-a (composition: wraps) -----
%% Every AddOn wraps a Drink
    AddOn o-- Drink: wraps
```
```mermaid
sequenceDiagram
    autonumber
    actor Client as POS
    participant SimpleCoffee as SimpleCoffee
    participant Milk as MilkAddOn
    participant Sugar as SugarAddOn
    participant HouseCoffee as HouseCoffee
    Note over Client, Milk: Build description
    Client ->> Milk: getDescription()
    activate Milk
    Milk ->> SimpleCoffee: getDescription()
    activate SimpleCoffee
    SimpleCoffee -->> Milk: "Simple Coffee"
    deactivate SimpleCoffee
    Milk -->> Client: "Simple Coffee, Milk"
    deactivate Milk
    Note over Client, Milk: Total cost
    Client ->> Milk: getCost()
    activate Milk
    Milk ->> SimpleCoffee: getCost()
    activate SimpleCoffee
    SimpleCoffee -->> Milk: 120.0
    deactivate SimpleCoffee
    Milk -->> Client: 120.0 + 20.0 for Milk -> total 140.0
    deactivate Milk
    Note over Client: Final: "Simple Coffee, Milk" | ₹140.0
```