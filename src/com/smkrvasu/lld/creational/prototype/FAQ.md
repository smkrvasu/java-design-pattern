* Q1. If you clone an object with references to mutable fields, what happens?
	* Scenario: Imagine cloning a Document object that contains a List<Paragraph>.
	* Explanation: By default, Java’s clone() does a shallow copy, meaning the new object points to the same list. If you modify the list in the clone, the original changes too. To avoid this, you must implement deep copy logic.
	* Takeaway: Prototype requires careful handling of references.
* Q2. Why might Prototype be preferred over Factory?
	* Scenario: You have a complex Car object with dozens of parts. Creating a new one from scratch is expensive.
	* Explanation: Instead of rebuilding, you can clone an existing car prototype and tweak it. This saves time and resources.
	* Takeaway: Prototype shines when object creation is costly.
* Q3. What happens if you clone an object that hasn’t been initialized?
	* Scenario: You clone a User object before setting its name or email.
	* Explanation: The clone just copies whatever state exists — possibly null values. It won’t magically initialize missing fields.
	* Takeaway: Cloning copies current state not intended defaults.
* Q4. Which is a risk of Prototype?
	* Scenario: You clone a ShoppingCart with a shared reference to a DiscountPolicy.
	* Explanation: If the policy object is mutable, changes in one cart affect all clones.
	* Takeaway: Shared mutable state is a hidden danger.
* Q5. How can you ensure deep cloning?
	* Scenario: You want each Employee clone to have its own independent Address.
	* Explanation: Override clone() to manually copy nested objects or use serialization.
	* Takeaway: Deep cloning requires explicit effort.