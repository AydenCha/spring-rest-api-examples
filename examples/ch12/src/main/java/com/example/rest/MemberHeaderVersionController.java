package com.example.rest;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/members")
public class MemberHeaderVersionController {

    @GetMapping(produces = "application/vnd.myapp.v1+json")
    public List<String> getMembersV1() {
        return List.of("UserA", "UserB");
    }

    @GetMapping(produces = "application/vnd.myapp.v2+json")
    public List<MemberDto> getMembersV2() {
        return List.of(new MemberDto("UserA", "Premium"), new MemberDto("UserB", "Normal"));
    }
}
