package com.example.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "User", description = "사용자 관리 API (가입, 조회, 수정)")
@RestController
@RequestMapping("/user")
public class UserController {

    @Operation(summary = "사용자 정보 조회", description = "회원 번호(ID)를 이용해 상세 정보를 조회합니다.")
    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable Long id) {
        return new UserResponse(id, "kim");
    }
}
