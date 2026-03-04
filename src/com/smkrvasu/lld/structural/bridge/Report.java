package com.smkrvasu.lld.structural.bridge;

public abstract class Report {
    protected Exporter exporter;

    protected Report(Exporter exporter) {
        this.exporter = exporter;
    }

    abstract void generate();
}