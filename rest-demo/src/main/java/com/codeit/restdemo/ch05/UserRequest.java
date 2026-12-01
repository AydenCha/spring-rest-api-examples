package com.codeit.restdemo.ch05;

// 요청 본문(JSON)을 받는 객체. POST와 PUT이 함께 씁니다.
public record UserRequest(String username, String email) {
}
