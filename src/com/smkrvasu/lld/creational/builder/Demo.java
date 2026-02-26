package com.smkrvasu.lld.creational.builder;

public class Demo {
    public static void main(String[] args) {
        HttpRequest request = new HttpRequest.Builder("https://api.example.com/data", "POST")
                .setHeaders("Content-Type: application/json")
                .setBody("{\"id\":123}")
                .build();
    }
}
