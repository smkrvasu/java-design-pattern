Dependency Inversion Principle (DIP)

* Problem: High-level modules (like Checkout) depend directly on low-level implementations (CreditCardPayment).
* Solution: Depend on abstractions (Payment), not concrete classes.