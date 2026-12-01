package com.codeit.restdemo.ch05;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users/{id}")
    public UserDto getUser(@PathVariable Long id) {
        return userService.findById(id);
    }

    @ResponseStatus(HttpStatus.CREATED) // 201 Created
    @PostMapping("/users")
    public UserDto createUser(@RequestBody UserRequest request) {
        return userService.save(request);
    }

    @PutMapping("/users/{id}") // 전체 교체
    public UserDto replaceUser(@PathVariable Long id, @RequestBody UserRequest request) {
        return userService.replace(id, request);
    }

    @PatchMapping("/users/{id}") // 부분 변경
    public UserDto updateEmail(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return userService.updateEmail(id, body.get("email"));
    }

    @ResponseStatus(HttpStatus.NO_CONTENT) // 204 No Content
    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.remove(id);
    }
}
