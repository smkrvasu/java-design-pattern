* Q1. What happens if mandatory fields aren’t set before .build()?
	* Scenario: You build a User without setting name.
	* Explanation: The object may be invalid unless the builder enforces validation.
	* Takeaway: Builders must guard against incomplete objects.
* Q2. Can you reuse the same builder instance?
	* Scenario: You use the same PizzaBuilder to create multiple pizzas.
	* Explanation: If you don’t reset state, toppings may carry over.
	* Takeaway: Builders should be reset or used once.
* Q3. Why is Builder better than telescoping constructors?
	* Scenario: A Car has 10 optional features.
	* Explanation: Instead of 10 constructors, Builder provides a fluent, readable way.
	* Takeaway: Builder improves clarity.
* Q4. How do you enforce immutability in Builder products?
	* Scenario: You build a Report object.
	* Explanation: Make product fields final and private, so once built, they can’t change.
	* Takeaway: Builder + immutability = safe design.
* Q5. What’s the difference between Builder and Factory?
	* Scenario: You want a House.
	* Explanation: Factory gives you a ready-made house in one call. Builder lets you construct it step by step (walls, roof, interior).
	* Takeaway: Builder = step-by-step, Factory = one-shot.