```mermaid
classDiagram
    direction LR

    class ChessPiece {
        <<interface>>
        +display(int row, int column)
    }
    class ChessPieceType {
        -String type;
        -String color;
        +ChessPieceType(String type, String color)
        +display(int row, int column)
    }
    class ChessPieceFactory {
        -pieces: Map<String, ChessPieceType>
        +getPiece(String type, String color) ChessPieceType
    }
    ChessPiece <|.. ChessPieceType
    ChessPieceFactory --> ChessPieceType
```