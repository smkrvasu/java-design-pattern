package com.smkrvasu.lld.structural.decorator;

public abstract class AddOn implements Drink {
    protected final Drink drink;

    public AddOn(Drink drink) {
        this.drink = drink;
    }

    @Override
    public String getDescription() {
        return drink.getDescription();
    }

    @Override
    public double getCost() {
        return drink.getCost();
    }
}
