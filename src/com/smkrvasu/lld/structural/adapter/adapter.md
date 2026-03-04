```mermaid
classDiagram
    direction LR

    class OrderService {
        +processPayment()
    }
    class PaymentResponse {
        -String transactionId
        -boolean success
        -double amount
        +PaymentResponse(String transactionId, boolean success, double amount)
    }
    class ExternalPaymentResponse {
        +String transaction_id
        +String status_code
        +double amount_paid
    }
    class PaymentResponseAdapter {
        +adapt(ExternalPaymentResponse external) PaymentResponse
    }
    OrderService --> PaymentResponseAdapter: uses
    PaymentResponseAdapter --> ExternalPaymentResponse: uses
    OrderService --> PaymentResponse: receives
```