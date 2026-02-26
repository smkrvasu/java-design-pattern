package com.smkrvasu.lld.creational.factory;

public class Demo {
    // move creation to one place
    // no dependency on concrete class
    // single point of change
    // additional business logic
    public static void main(String[] args) {
        EmailNotification email = (EmailNotification) NotificationFactory.getInstance("Email");
        email.send("message");

        SmsNotification sms = (SmsNotification) NotificationFactory.getInstance("SMS");
        sms.send("message");
    }
}
