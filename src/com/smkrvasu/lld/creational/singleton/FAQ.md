* Q1. Which can break Singleton?
	* Scenario: You’ve built a Singleton Logger.
	* Explanation: Reflection can call the private constructor, serialization can create new instances, and cloning can duplicate.
	* Takeaway: Singleton isn’t bulletproof without safeguards.
* Q2. How to prevent multiple instances during serialization?
	* Scenario: You serialize a Singleton Config object and deserialize it later.
	* Explanation: Normally, deserialization creates a new object. To fix this, override readResolve() to return the existing instance.
	* Takeaway: Serialization requires special handling.
* Q3. Which ensures thread-safe lazy initialization?
	* Scenario: Multiple threads try to access a Singleton DatabaseConnection.
	* Explanation: Double-checked locking with volatile ensures only one instance is created, even under concurrency.
	* Takeaway: Thread safety is critical in Singleton.
* Q4. Why is Singleton controversial?
	* Scenario: A Singleton GlobalSettings is used everywhere.
	* Explanation: This introduces global state, making testing harder and coupling tighter.
	* Takeaway: Singleton can be an antipattern if misused.
* Q5. What happens if you use reflection to access private constructor?
	* Scenario: A hacker uses reflection to call the private constructor of your Singleton.
	* Explanation: A new instance is created, breaking the Singleton guarantee.
	* Takeaway: Reflection is a known vulnerability.