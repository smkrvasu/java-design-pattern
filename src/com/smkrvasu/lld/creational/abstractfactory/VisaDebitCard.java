package com.smkrvasu.lld.creational.abstractfactory;

public class VisaDebitCard implements Card {
    @Override
    public void validate() {
        System.out.println("Validating VisaDebitCard");
    }
}
