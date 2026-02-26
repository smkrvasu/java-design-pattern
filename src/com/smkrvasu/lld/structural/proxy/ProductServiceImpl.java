package com.smkrvasu.lld.structural.proxy;

public class ProductServiceImpl implements ProductService {
    @Override
    public String getName(int id) {
        return "Product";
    }
}
