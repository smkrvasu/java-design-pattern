package com.smkrvasu.lld.structural.facade;

public class Demo {
    public static void main(String[] args) {
        CheckoutFacade facade = new CheckoutFacade();
        facade.checkout("Bob", "Laptop", 1, 1000.0, "123 Main st");
    }
}
