package com.example.rest;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverters;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// WebMvcConfigurer: Spring MVC 설정을 바꾸고 싶은 부분만 오버라이드하는 인터페이스
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void configureMessageConverters(HttpMessageConverters.ServerBuilder builder) {
        // 기본 컨버터(JSON 등) 목록의 맨 뒤에 추가한다.
        // Accept를 적지 않은 요청은 계속 JSON으로, Accept: application/x-yaml 요청만 YAML로 응답한다.
        builder.configureMessageConvertersList(converters -> converters.add(new YamlMessageConverter()));
    }
}
