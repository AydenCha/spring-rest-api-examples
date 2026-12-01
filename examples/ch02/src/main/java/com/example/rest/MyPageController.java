package com.example.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyPageController {

    private final UserService userService;

    public MyPageController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/mypage")
    public ResponseEntity<UserInfo> myPage(@AuthenticationPrincipal JwtAuthentication auth) {
        // 세션을 조회하지 않고, 요청의 토큰에서 꺼낸 사용자 정보만으로 처리한다
        return ResponseEntity.ok(userService.findInfo(auth.userId()));
    }
}
