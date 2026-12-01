package com.example.rest;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerGroupConfig {

    @Bean
    public GroupedOpenApi adminGroup() {
        return GroupedOpenApi.builder()
            .group("admin")             // 그룹 이름
            .pathsToMatch("/admin/**")  // 포함할 경로 패턴
            .build();
    }

    @Bean
    public GroupedOpenApi userGroup() {
        return GroupedOpenApi.builder()
            .group("user")
            .pathsToMatch("/user/**")
            .build();
    }
}
