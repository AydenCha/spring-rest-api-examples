package com.springboot.advice;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
public class MemberController {

    @GetMapping("/members/{id}")
    public String getMember(@PathVariable @Positive(message = "회원 번호는 1 이상이어야 합니다") Long id) {
        if (id != 1L) {
            throw new MemberNotFoundException("회원을 찾을 수 없습니다: " + id);
        }
        return "홍길동";
    }

    @PostMapping("/members")
    public ResponseEntity<MemberPostDto> postMember(@Valid @RequestBody MemberPostDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(request);
    }
}
