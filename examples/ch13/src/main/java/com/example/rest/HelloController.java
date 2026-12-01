package com.example.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "인사 관리", description = "사용자에게 인사를 건네는 기본 API 그룹입니다.")
@RestController
@RequestMapping("/hello")
public class HelloController {

    @Operation(
        summary = "인사 메시지 조회",
        description = "서버가 클라이언트에게 'Hello, Swagger!'라는 문자열을 반환합니다."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "인사말 조회 성공")
    })
    @GetMapping
    public String sayHello() {
        return "Hello, Swagger!";
    }
}
