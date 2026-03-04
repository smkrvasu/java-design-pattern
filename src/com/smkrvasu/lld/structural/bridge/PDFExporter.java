package com.smkrvasu.lld.structural.bridge;

public class PDFExporter implements Exporter {
    @Override
    public void export(String content) {
        System.out.println("Exporting PDF: " + content);
    }
}
