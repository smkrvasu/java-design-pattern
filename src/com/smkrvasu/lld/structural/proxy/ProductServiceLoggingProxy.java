package com.smkrvasu.lld.structural.proxy;

public class ProductServiceLoggingProxy implements ProductService {

    private final ProductService target;

    public ProductServiceLoggingProxy(ProductService target) {
        this.target = target;
    }

    @Override
    public String getName(int id) {
        System.out.println("[LOG] Enter getName(" + id + ")");
        String result = target.getName(id);
        System.out.println("[LOG] Exit getName -> " + result);
        return result;
    }
}
