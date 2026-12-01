package com.example.rest;

import java.time.LocalDate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public UserResponseDto get(@PathVariable Long id) {
        // 확인용 고정 값: email은 null, password는 값이 있음
        return new UserResponseDto(id, "minji", null, "secret123", LocalDate.of(2000, 1, 15));
    }
}
