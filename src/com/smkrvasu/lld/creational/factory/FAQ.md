* Q1. Why use Factory Method?
	* Scenario: You want to create different types of Shape (Circle, Square) without exposing new.
	* Explanation: Factory Method encapsulates creation and supports polymorphism.
	* Takeaway: It hides creation logic.
* Q2. What happens if factory returns null?
	* Scenario: A ShapeFactory returns null for an unknown type.
	* Explanation: The client must handle it, or risk a NullPointerException.
	* Takeaway: Factories should fail gracefully.
* Q3. How does Factory Method support Open/Closed Principle?
	* Scenario: You add a new Triangle class.
	* Explanation: You extend the factory without modifying client code.
	* Takeaway: Factory supports extension without breaking existing code.
* Q4. Which is a drawback of Factory Method?
	* Scenario: You have dozens of product types.
	* Explanation: Each requires its own factory subclass, leading to class explosion.
	* Takeaway: Too many subclasses can be a burden.
* Q5. What happens if client bypasses factory?
	* Scenario: Client directly calls new Circle().
	* Explanation: This breaks encapsulation and flexibility, defeating the purpose of the factory.
	* Takeaway: Always use the factory.