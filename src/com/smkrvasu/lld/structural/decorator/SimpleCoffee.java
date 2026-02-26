package com.smkrvasu.lld.structural.decorator;

public class SimpleCoffee implements Drink {
    @Override
    public String getDescription() {
        return "SimpleCoffee";
    }

    @Override
    public double getCost() {
        return 120.0;
    }
}
