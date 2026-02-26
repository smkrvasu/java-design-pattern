package com.smkrvasu.lld.structural.decorator;

public class SugarAddOn extends AddOn {
    public SugarAddOn(Drink drink) {
        super(drink);
    }

    @Override
    public String getDescription() {
        return drink.getDescription() + ", Sugar";
    }
}
