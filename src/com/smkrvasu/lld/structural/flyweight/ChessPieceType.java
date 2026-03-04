package com.smkrvasu.lld.structural.flyweight;

public class ChessPieceType implements ChessPiece {
    // intrinsic
    private final String type;
    private final String color;

    public ChessPieceType(String type, String color) {
        this.type = type;
        this.color = color;
    }

    // extrinsic
    @Override
    public void display(int row, int column) {
        System.out.println(color + " " + type + " at (" + row + "," + column + ")");
    }
}
