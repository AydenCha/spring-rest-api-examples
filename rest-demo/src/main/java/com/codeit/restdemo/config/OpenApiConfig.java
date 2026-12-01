package com.codeit.restdemo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger UI(SpringDoc) 설정.
 * - 문서 JSON: /v3/api-docs, 화면: /swagger-ui.html (application.yml에서 경로를 바꿨습니다)
 * - 그룹을 나누면 화면 위쪽 드롭다운에서 버전별로 골라 볼 수 있습니다.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI restDemoOpenApi() {
        return new OpenAPI().info(new Info()
                .title("rest-demo API")
                .version("v1")
                .description("RESTful API 설계와 구현 실습용 게시글, 댓글 API")
                .license(new License().name("Codeit Sprint")));
    }

    @Bean
    public GroupedOpenApi v1Api() {
        return GroupedOpenApi.builder()
                .group("v1")
                .pathsToMatch("/api/v1/**")
                .build();
    }

    @Bean
    public GroupedOpenApi v2Api() {
        return GroupedOpenApi.builder()
                .group("v2")
                .pathsToMatch("/api/v2/**")
                .build();
    }
}