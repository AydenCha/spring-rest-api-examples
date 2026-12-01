package com.example.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @RestController의 내부 구조
 * - @Controller: 이 클래스가 Spring MVC의 컨트롤러임을 나타냄
 * - @ResponseBody: 메서드의 반환값을 ViewResolver로 보내지 않고, HTTP 응답 본문(Body)에 직접 기록함
 */
@RestController // 클래스에 붙이면 모든 메서드에 @ResponseBody가 적용됨
@RequestMapping("/api/v1")
public class UserRestController {

    // 문자열 반환: StringHttpMessageConverter가 평문(text/plain)으로 응답함
    // 실행 결과 Content-Type: text/plain;charset=UTF-8, 본문: Welcome to our API
    @GetMapping("/banner")
    public String getBanner() {
        return "Welcome to our API";
    }

    // 객체 반환: JacksonJsonHttpMessageConverter(Spring Boot 3까지는 MappingJackson2HttpMessageConverter)가
    // JSON(application/json)으로 직렬화함. getter 이름(getUsername -> username)이 JSON 항목 이름이 됨
    // 실행 결과 본문: {"username":"admin","email":"admin@example.com"}
    @GetMapping("/profile")
    public ProfileDto getProfile() {
        return new ProfileDto("admin", "admin@example.com");
    }
}
