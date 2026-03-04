* Q1. What is the Flyweight Pattern?
    * Scenario: A chessboard has 32 pieces with repeated types.
    * Explanation: Flyweight shares intrinsic state (type, color) and passes extrinsic state (position) at runtime.
    * Takeaway: Reduces memory usage for large numbers of similar objects.
* Q2. Why use Flyweight in a chess game?
    * Scenario: Multiple pawns of the same color.
    * Explanation: Only one object per type/color is created and reused for all pawns.
    * Takeaway: Memory-efficient and fast, especially for games with many pieces.
* Q3. What is intrinsic vs extrinsic state?
    * Scenario: Pieces look the same but are on different board positions.
    * Explanation: Intrinsic = shared (type, color); Extrinsic = unique per piece (row, column).
    * Takeaway: Separating intrinsic and extrinsic state allows object sharing.
* Q4. Can Flyweight objects be reused across different boards?
    * Scenario: Two players start a new game.
    * Explanation: Yes, the same flyweight objects can be reused; only extrinsic state changes.
    * Takeaway: Flyweight maximizes sharing and reduces object creation.
* Q5. Difference between Flyweight and Singleton?
    * Scenario: Reusing objects efficiently.
    * Explanation: Singleton restricts one instance globally, Flyweight allows many shared instances for repeated types.
    * Takeaway: Flyweight = shared multiple instances; Singleton = single instance.