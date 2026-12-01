package com.codeit.restdemo.ch05;

// 응답 본문으로 나가는 사용자 정보
public record UserDto(Long id, String username, String email) {
}
