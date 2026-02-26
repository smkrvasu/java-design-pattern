package com.smkrvasu.lld.creational.abstractfactory;

public class MastercardCreditCard implements Card {
    @Override
    public void validate() {
        System.out.println("Validating MastercardCreditCard");
    }
}
