```mermaid
classDiagram
    direction LR

    class InventoryService {
        +checkStock(String product, int quantity) boolean
        +updateStock(String product, int quantity)
    }
    class PaymentService {
        +pay(String user, double amount)
    }
    class NotificationService {
        +notify(String user, String s)
    }
    class ShippingService {
        +ship(String product, String address)
    }
    class CheckoutFacade {
        -InventoryService inventory
        -PaymentService payment
        -NotificationService notification
        -ShippingService shipping
        +CheckoutFacade()
        +checkout(String user, String product, int quantity, double amount, String address)
    }
    CheckoutFacade --> InventoryService
    CheckoutFacade --> PaymentService
    CheckoutFacade --> NotificationService
    CheckoutFacade --> ShippingService
```