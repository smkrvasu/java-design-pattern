package com.smkrvasu.lld.structural.decorator;

public class Demo {
    public static void main(String[] args) {
        // Order A: Simple Coffee + Milk
        Drink orderA = new MilkAddOn(new SimpleCoffee());
        System.out.printf("%-60s ₹%.2f%n", orderA.getDescription(), orderA.getCost());
        // Order B: House Coffee + Sugar + Milk
        Drink orderB = new MilkAddOn(new SugarAddOn(new HouseCoffee()));
        System.out.printf("%-60s ₹%.2f%n", orderB.getDescription(), orderB.getCost());
    }
}