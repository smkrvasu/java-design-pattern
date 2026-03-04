package com.smkrvasu.lld.structural.bridge;

public class Demo {
    public static void main(String[] args) {
        Report salesPDF = new SalesReport(new PDFExporter());
        Report salesJSON = new SalesReport(new JSONExporter());
        Report inventoryPDF = new InventoryReport(new PDFExporter());
        Report inventoryJSON = new InventoryReport(new JSONExporter());

        salesPDF.generate();
        salesJSON.generate();
        inventoryPDF.generate();
        inventoryJSON.generate();
    }
}
