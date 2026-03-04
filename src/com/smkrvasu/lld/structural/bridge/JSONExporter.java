package com.smkrvasu.lld.structural.bridge;

public class JSONExporter implements Exporter {
    @Override
    public void export(String content) {
        System.out.println("Exporting JSON: {" + "\"report\":\"" + content + "\"}");
    }
}
