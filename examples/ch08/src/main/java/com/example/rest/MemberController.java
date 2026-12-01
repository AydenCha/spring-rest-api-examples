package com.example.rest;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    // POST /api/members/signup
    @PostMapping("/signup")
    public ResponseEntity<MemberDto> signup(@Valid @RequestBody SignupRequest request) {
        // 검증을 통과한 요청만 여기까지 옵니다. 예제라서 저장 대신 id 1을 붙여 돌려줍니다.
        MemberDto saved = new MemberDto(1L, request.name(), request.email());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
