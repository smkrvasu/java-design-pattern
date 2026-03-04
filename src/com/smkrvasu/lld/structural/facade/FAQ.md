* Q1. What is the Facade Pattern?
    * Scenario: Online store has multiple subsystems (inventory, payment, shipping).
    * Explanation: Facade provides a simplified interface (checkout()) hiding complexity.
    * Takeaway: Simplifies client access to complex systems.
* Q2. Why use Facade in e-commerce?
    * Scenario: Clients must book orders without managing each subsystem individually.
    * Explanation: Facade orchestrates inventory check, payment, shipping, notifications.
    * Takeaway: Reduces client-subsystem coupling and improves maintainability.
* Q3. Can multiple clients use the same facade?
    * Scenario: Web, mobile, and third-party apps all need checkout functionality.
    * Explanation: Facade acts as a single point of access for all clients.
    * Takeaway: One facade interface can serve multiple clients consistently.
* Q4. What happens if a subsystem changes?
    * Scenario: Payment gateway changes from Stripe to PayPal.
    * Explanation: Only Facade needs updates; clients remain unaffected.
    * Takeaway: Facade decouples clients from subsystem implementation changes.
* Q5. Difference between Facade and Adapter?
    * Scenario: Integrating multiple payment gateways with a unified interface.
    * Explanation: Adapter converts incompatible interfaces, Facade simplifies access to complex systems.
    * Takeaway: Adapter = interface conversion; Facade = system simplification.