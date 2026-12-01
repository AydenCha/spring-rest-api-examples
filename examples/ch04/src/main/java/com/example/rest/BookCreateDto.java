package com.example.rest;

public class BookCreateDto {
    private String title;

    public BookCreateDto() { }

    public BookCreateDto(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}
