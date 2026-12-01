package com.example.rest;

public class TaskCreateDto {
    private String title;

    public TaskCreateDto() { }

    public TaskCreateDto(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}
