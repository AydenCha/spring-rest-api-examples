package com.example.rest;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/members")
public class MemberV1Controller {

    @GetMapping
    public List<String> getMembers() {
        return List.of("UserA", "UserB"); // v1: 이름만
    }
}
