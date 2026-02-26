package com.smkrvasu.lld.creational.factory;

public class SmsNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println("SMS sent successfully");
    }
}
