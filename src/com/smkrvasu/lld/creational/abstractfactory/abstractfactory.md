```mermaid
classDiagram
    direction LR

    class Card {
        <<interface>>
        +validate() void
    }
    class VisaDebitCard {
        +validate() void
    }
    class VisaCreditCard {
        +validate() void
    }
    class MastercardDebitCard {
        +validate() void
    }
    class MastercardCreditCard {
        +validate() void
    }
    Card <|-- VisaDebitCard
    Card <|-- VisaCreditCard
    Card <|-- MastercardDebitCard
    Card <|-- MastercardCreditCard

    class CardFactory {
        <<interface>>
        +createVisa() Card
        +createMastercard() Card
    }
    class CreditCardFactory {
        +createVisa() Card
        +createMastercard() Card
    }
    class DebitCardFactory {
        +createVisa() Card
        +createMastercard() Card
    }
    CardFactory <|-- CreditCardFactory
    CardFactory <|-- DebitCardFactory

    class PaymentService {
        -factory: CardFactory
        +PaymentService(factory: CardFactory)
        +processVisa() void
        +processMastercard() void
    }
    PaymentService --> CardFactory: uses
    CreditCardFactory --> VisaCreditCard: creates
    CreditCardFactory --> MastercardCreditCard: creates
    DebitCardFactory --> VisaDebitCard: creates
    DebitCardFactory --> MastercardDebitCard: creates
```
```mermaid
sequenceDiagram
    autonumber
    actor Client
    participant PaymentService as PaymentService
    participant CardFactory as CardFactory
    participant Card as Card(Product)
    Note over Client: Configure credit card family
    Client ->> PaymentService: new PaymentService(new CreditCardFactory)
    Client ->> PaymentService: processVisa()
    PaymentService ->> CardFactory: createVisa()
    CardFactory -->> PaymentService: VisaCreditCard
    PaymentService ->> Card: validate()
    Note over Client: Swap to Debit family(no client logic change)
    Client ->> PaymentService: new PaymentService(new DebitCardFactory)
    Client ->> PaymentService: processMastercard()
    PaymentService ->> CardFactory: createMastercard()
    CardFactory -->> PaymentService: MastercardDebitCard
    PaymentService ->> Card: validate()
```