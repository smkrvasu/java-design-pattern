package com.smkrvasu.lld.creational.factory;

public class NotificationFactory {

    public static Notification getInstance(String type) {
        if ("Email".equals(type)) {
            return new EmailNotification();
        } else if ("SMS".equals(type)) {
            return new SmsNotification();
        }
        throw new IllegalArgumentException("Undefined type: " + type);
    }
}
