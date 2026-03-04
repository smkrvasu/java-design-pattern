package com.smkrvasu.lld.structural.flyweight;

public class Demo {
    public static void main(String[] args) {
        ChessPiece whiteQueen = ChessPieceFactory.getPiece("Queen", "White");
        ChessPiece blackKnight = ChessPieceFactory.getPiece("Knight", "Black");

        whiteQueen.display(2,1);
        blackKnight.display(2,2);
    }
}
