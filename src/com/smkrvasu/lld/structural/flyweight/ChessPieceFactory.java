package com.smkrvasu.lld.structural.flyweight;

import java.util.Map;
import java.util.HashMap;

public class ChessPieceFactory {
    private static Map<String, ChessPieceType> pieces = new HashMap<>();

    public static ChessPieceType getPiece(String type, String color) {
        String key = type + "-" + color;
        pieces.putIfAbsent(key, new ChessPieceType(type, color));
        return pieces.get(key);
    }
}
