package com.example.rest;

public class TaskDto {
    private Long id;
    private Long projectId;
    private String title;

    public TaskDto(Long id, Long projectId, String title) {
        this.id = id;
        this.projectId = projectId;
        this.title = title;
    }

    public Long getId() { return id; }
    public Long getProjectId() { return projectId; }
    public String getTitle() { return title; }
}
