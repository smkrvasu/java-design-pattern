package com.smkrvasu.lld.structural.decorator;

public class MilkAddOn extends AddOn {
    public MilkAddOn(Drink drink) {
        super(drink);
    }

    @Override
    public String getDescription() {
        return drink.getDescription() + ", Milk";
    }

    @Override
    public double getCost() {
        return drink.getCost() + 20.0;
    }
}
