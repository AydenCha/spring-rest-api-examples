package com.example.rest;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 식별: GET /users/42
    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable Long id) {
        return userService.findById(id);
    }

    // 조건: GET /users?role=admin&page=0&size=10
    @GetMapping
    public List<UserDto> listUsers(
            @RequestParam(required = false) String role, // 없으면 null(전체)
            @RequestParam(defaultValue = "0") int page,  // 없으면 0
            @RequestParam(defaultValue = "10") int size  // 없으면 10
    ) {
        return userService.search(role, page, size);
    }
}
