package com.smkrvasu.lld.structural.proxy;

public class ProductDemo {
    public static void main(String[] args) {
        ProductService real = new ProductServiceImpl();
        ProductServiceLoggingProxy proxy = new ProductServiceLoggingProxy(real);
        String name = proxy.getName(1);
        System.out.println("Result: " + name);
    }
}
