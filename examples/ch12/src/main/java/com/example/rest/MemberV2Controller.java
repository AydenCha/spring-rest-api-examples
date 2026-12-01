package com.example.rest;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v2/members")
public class MemberV2Controller {

    @GetMapping
    public List<MemberDto> getMembers() {
        return List.of(new MemberDto("UserA", "Premium"), new MemberDto("UserB", "Normal")); // v2: 이름 + 등급
    }
}
