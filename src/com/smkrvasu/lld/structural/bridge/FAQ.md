* What is the Bridge Pattern?
	* Scenario: You have multiple types of reports (Sales, Inventory) and multiple formats (PDF, JSON). Creating a class for every combination is cumbersome.
	* Explanation: Bridge separates abstraction (Report) from implementation (Exporter) so both can vary independently.
	* Takeaway: Avoids class explosion and improves flexibility and maintainability.
* When should we use the Bridge Pattern?
	* Scenario: Your system needs to support new types of reports and new export formats frequently.
	* Explanation: Bridge allows independent extension of reports and exporters without modifying existing classes.
	* Takeaway: Use Bridge when you want to decouple abstraction from implementation.
* How is Bridge different from Adapter?
	* Scenario: You want to integrate an old payment system into a new architecture.
	* Explanation: Adapter converts incompatible interfaces; Bridge decouples abstraction from implementation for extensibility.
	* Takeaway: Adapter solves compatibility problems; Bridge solves independent extensibility problems.
* How does Bridge help in microservices?
	* Scenario: Microservices need to generate reports in multiple formats (PDF, JSON) without coupling to exporters.
	* Explanation: Each service uses a Report abstraction and delegates export logic to different Implementors. Adding new formats or reports doesn’t break services.
	* Takeaway: Bridge increases maintainability and scalability in distributed systems.
* Can Bridge be combined with Factory Pattern?
	* Scenario: You want to create Report objects dynamically at runtime based on user selection.
	* Explanation: Factory creates the appropriate Report and injects the correct Exporter (Implementor). Bridge handles abstraction-implementation separation.
	* Takeaway: Bridge + Factory enables flexible object creation with independent extension.
* What happens if we don’t use Bridge?
	* Scenario: You have 3 report types and 3 formats.
	* Explanation: You’d need 9 concrete classes for all combinations (SalesPDF, SalesJSON, InventoryPDF …).
	* Takeaway: Code becomes hard to maintain and extend; Bridge prevents class explosion.