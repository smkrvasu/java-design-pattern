* Q1. Why not directly use the external response class?
	* Scenario: External Payment API format differs from internal model.
	* Explanation: Adapter converts the external response into the expected internal model.
	* Takeaway: Decouples microservices from third-party APIs.
* Q2. Adapter vs DTO mapping?
	* Scenario: Mapping JSON from API to internal object.
	* Explanation: Adapter is a structural design pattern; DTO mapping is just field conversion.
	* Takeaway: Adapter provides reusable interface compatibility, not just data mapping.
* Q3. External API changes?
	* Scenario: Payment API changes status_code format.
	* Explanation: Only the Adapter logic needs updating, leaving business logic untouched.
	* Takeaway: Adapter isolates your system from external changes.
* Q4. Integrating multiple payment providers
	* Scenario: Your system needs to support PayPal, Stripe, and Razorpay.
	* Explanation: Each provider has a different API; Adapter unifies them under one interface.
	* Takeaway: Adapter allows seamless switching or addition of new providers.
* Q5. Third-party messaging system
	* Scenario: Consuming Kafka messages from multiple services with different schemas.
	* Explanation: Adapter standardizes message format for internal processing.
	* Takeaway: Keeps services decoupled and simplifies message handling.