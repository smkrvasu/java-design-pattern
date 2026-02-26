package com.smkrvasu.lld.structural.decorator;

public class HouseCoffee implements Drink {
    @Override
    public String getDescription() {
        return "HouseCoffee";
    }

    @Override
    public double getCost() {
        return 150.0;
    }
}
