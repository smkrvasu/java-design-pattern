package com.smkrvasu.lld.creational.abstractfactory;

public class VisaCreditCard implements Card {
    @Override
    public void validate() {
        System.out.println("Validating VisaCreditCard");
    }
}
