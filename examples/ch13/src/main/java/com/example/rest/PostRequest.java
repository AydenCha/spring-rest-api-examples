package com.example.rest;

import io.swagger.v3.oas.annotations.media.Schema;

public record PostRequest(
        @Schema(description = "게시글 제목", example = "SpringDoc 학습 가이드",
                requiredMode = Schema.RequiredMode.REQUIRED)
        String title,

        @Schema(description = "게시글 본문", example = "Swagger를 활용한 문서화 실습 내용입니다.")
        String content) {
}
