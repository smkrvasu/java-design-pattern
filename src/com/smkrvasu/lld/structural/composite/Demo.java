package com.smkrvasu.lld.structural.composite;

public class Demo {
    public static void main(String[] args) {
        // Individual services
        TravelComponent flight = new Service("flight", 1000);
        TravelComponent hotel = new Service("hotel", 500);
        TravelComponent tour = new Service("tour", 200);
        // Basic package
        TravelPackage holidayPackage = new TravelPackage("holidayPackage");
        holidayPackage.addComponent(flight);
        holidayPackage.addComponent(hotel);
        // Premium package (nested composite)
        TravelPackage premiumPackage = new TravelPackage("premiumPackage");
        premiumPackage.addComponent(holidayPackage);
        premiumPackage.addComponent(hotel);

        flight.showDetails();
        holidayPackage.showDetails();
        premiumPackage.showDetails();
    }
}
