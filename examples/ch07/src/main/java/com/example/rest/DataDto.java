package com.example.rest;

public class DataDto {
    private final String name;
    private final int value;

    public DataDto(String name, int value) {
        this.name = name;
        this.value = value;
    }

    public String getName() { return name; }
    public int getValue() { return value; }
}
