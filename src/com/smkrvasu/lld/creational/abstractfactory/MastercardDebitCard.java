package com.smkrvasu.lld.creational.abstractfactory;

public class MastercardDebitCard implements Card {
    @Override
    public void validate() {
        System.out.println("Validating MastercardDebitCard");
    }
}
