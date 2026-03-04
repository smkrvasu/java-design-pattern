package com.smkrvasu.lld.structural.bridge;

public class InventoryReport extends Report {
    public InventoryReport(Exporter exporter) {
        super(exporter);
    }

    @Override
    void generate() {
        String content = "Inventory Report Content";
        exporter.export(content);
    }
}
