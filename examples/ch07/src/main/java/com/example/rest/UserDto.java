package com.example.rest;

// 응답 DTO: getter 이름이 JSON 항목 이름이 된다 -> {"id":7,"username":"bob"}
public class UserDto {
    private final Long id;
    private final String username;

    public UserDto(Long id, String username) {
        this.id = id;
        this.username = username;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
}
