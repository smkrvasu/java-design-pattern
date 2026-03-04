package com.smkrvasu.lld.structural.facade;

public class InventoryService {
    public boolean checkStock(String product, int quantity) {
        System.out.println("Stock available");
        return true;
    }

    public void updateStock(String product, int quantity) {
        System.out.println("Inventory updated");
    }
}
