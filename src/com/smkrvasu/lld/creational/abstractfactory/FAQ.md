* Q1. Abstract Factory is best for?
	* Scenario: You need UI components for Windows, macOS, Linux.
	* Explanation: Abstract Factory provides families of related objects (buttons, menus) without tying to concrete classes.
	* Takeaway: It’s about product families.
* Q2. What happens if you add a new product family?
	* Scenario: You add Android support to your GUI library.
	* Explanation: You must create a new factory implementation.
	* Takeaway: Adding families requires new factories.
* Q3. Can Abstract Factory be combined with Singleton?
	* Scenario: You want only one factory instance per OS.
	* Explanation: Yes, you can make the factory itself a Singleton.
	* Takeaway: Patterns can be combined.
* Q4. What if one product requires parameters while others don’t?
	* Scenario: A Dialog needs a title, but Button doesn’t.
	* Explanation: The factory must adapt with overloaded methods or builders.
	* Takeaway: Abstract Factory must handle varied product needs.
* Q5. What’s the main risk of Abstract Factory?
	* Scenario: Client code depends heavily on factory interfaces.
	* Explanation: This can lead to tight coupling, making changes harder.
	* Takeaway: Flexibility comes at a cost.