package com.example.rest;

import java.util.List;
import org.springframework.stereotype.Service;

// 연습용 서비스: DB 대신 정해진 사용자 세 명으로 응답합니다.
@Service
public class UserService {
    private final List<UserDto> users = List.of(
            new UserDto(1L, "alice", "user"),
            new UserDto(2L, "bob", "admin"),
            new UserDto(3L, "carol", "user"));

    public UserDto findById(Long id) {
        return users.stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
    }

    public List<UserDto> search(String role, int page, int size) {
        return users.stream()
                .filter(u -> role == null || u.getRole().equals(role)) // role이 없으면 전체
                .skip((long) page * size)                               // 앞 페이지만큼 건너뛰고
                .limit(size)                                            // 한 페이지 크기만큼
                .toList();
    }
}
