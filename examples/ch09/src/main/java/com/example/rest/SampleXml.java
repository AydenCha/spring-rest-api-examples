package com.example.rest;

public class SampleXml {
    private String name;
    private int value;

    public SampleXml() {}
    public SampleXml(String name, int value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public int getValue() { return value; }
}
