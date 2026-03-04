package com.smkrvasu.lld.structural.bridge;

public class SalesReport extends Report {
    public SalesReport(Exporter exporter) {
        super(exporter);
    }

    @Override
    void generate() {
        String content = "Sales Report Content";
        exporter.export(content);
    }
}