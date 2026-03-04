* Q1. Why use Composite?
    * Scenario: TravelPackage has flights, hotels, and nested packages.
    * Explanation: Treat individual components and composite packages uniformly.
    * Takeaway: Simplifies client code and supports part-whole hierarchy.
* Q2. Can packages contain other packages?
    * Scenario: Europe Package contains a Paris Package.
    * Explanation: Composite (TravelPackage) can hold other TravelComponents, including other composites.
    * Takeaway: Supports nested or hierarchical structures easily.
* Q3. How to calculate total price?
    * Scenario: Europe Package has multiple flights and hotels.
    * Explanation: getPrice() aggregates the price of all children recursively.
    * Takeaway: Client doesn’t need to know if a component is a leaf or composite.
* Q4. Adding new component types?
    * Scenario: You want to add CarRental to the package.
    * Explanation: Implement TravelComponent interface in CarRental.
    * Takeaway: No changes required in TravelPackage or client code.
* Q5. When not to use Composite?
    * Scenario: Only one level of components, no nested structures.
    * Explanation: Composite adds unnecessary abstraction.
    * Takeaway: Use Composite only when a part-whole hierarchy exists or may grow.