package com.smkrvasu.lld.structural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite: Travel Package (contains multiple services or other packages)
 */
public class TravelPackage implements TravelComponent {

    private String name;
    private List<TravelComponent> components = new ArrayList<>();

    public TravelPackage(String name) {
        this.name = name;
    }

    public void addComponent(TravelComponent component) {
        components.add(component);
    }

    @Override
    public void showDetails() {
        System.out.println("Package: " + name);
        for (TravelComponent component : components) {
            component.showDetails();
        }
    }
}
