* Q1. What is the Observer Pattern?
    * Scenario: Stock price changes, multiple traders and dashboards need updates.
    * Explanation: Subject notifies registered observers automatically.
    * Takeaway: Decouples subject and observers; supports dynamic subscription.
* Q2. When to use Observer?
    * Scenario: You have one-to-many dependencies, e.g., stock updates, news feeds, GUI events.
    * Explanation: Observers can subscribe/unsubscribe without changing the subject.
    * Takeaway: Best for dynamic, event-driven systems.
* Q3. Difference between Observer and Mediator?
    * Scenario: Multiple components communicate in a system.
    * Explanation: Observer = one-to-many, Mediator = many-to-many central coordination.
    * Takeaway: Observer = notification pattern, Mediator = communication hub.
* Q4. What if too many observers exist?
    * Scenario: 10,000 traders registered for stock updates.
    * Explanation: Could impact performance; consider event batching or async notifications.
    * Takeaway: Observer is powerful but may need optimization in high-volume systems.
* Q5. Difference between Push and Pull model in Observer?
    * Scenario: Subject notifies observers with or without data.
    * Explanation: Push = Subject sends data; Pull = Observer fetches data from Subject.
    * Takeaway: Choose model depending on data volume and coupling preference.