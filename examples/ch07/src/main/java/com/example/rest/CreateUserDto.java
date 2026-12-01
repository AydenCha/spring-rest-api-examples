package com.example.rest;

// 요청 DTO: Jackson이 기본 생성자로 객체를 만든 뒤 setter로 JSON 값을 채운다
public class CreateUserDto {
    private String username;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}
