package com.smkrvasu.lld.structural.composite;

/**
 * Leaf: Single service (like Flight, Hotel, Tour)
 */
public class Service implements TravelComponent {

    private String name;
    private double price;

    public Service(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public void showDetails() {
        System.out.println("Service: " + name + " | Price: $" + price);
    }
}
