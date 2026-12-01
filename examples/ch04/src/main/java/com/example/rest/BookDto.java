package com.example.rest;

public class BookDto {
    private Long id;
    private String title;

    public BookDto(Long id, String title) {
        this.id = id;
        this.title = title;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
}
