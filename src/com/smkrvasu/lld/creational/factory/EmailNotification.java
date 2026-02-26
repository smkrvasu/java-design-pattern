package com.smkrvasu.lld.creational.factory;

public class EmailNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println("Email sent successfully");
    }
}
