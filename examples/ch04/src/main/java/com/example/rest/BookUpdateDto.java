package com.example.rest;

public class BookUpdateDto {
    private String title;

    public BookUpdateDto() { }

    public BookUpdateDto(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}
