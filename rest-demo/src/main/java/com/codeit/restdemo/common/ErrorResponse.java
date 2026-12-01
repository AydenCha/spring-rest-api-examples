package com.codeit.restdemo.common;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.List;

/**
 * 실패 응답의 모양을 하나로 고정합니다.
 * - status: HTTP 상태 코드 (전송 계층의 결과)
 * - code: 애플리케이션 에러 코드 (클라이언트가 분기에 쓰는 값)
 * - message: 사람이 읽는 설명
 * - errors: 필드 검증 실패 목록 (없으면 응답에서 빠진다)
 */
@Schema(description = "에러 응답")
public record ErrorResponse(
        Instant timestamp,
        int status,
        String code,
        String message,
        String path,
        List<FieldError> errors) {

    public record FieldError(String field, Object rejectedValue, String message) {
    }

    public static ErrorResponse of(int status, String code, String message, String path) {
        return new ErrorResponse(Instant.now(), status, code, message, path, null);
    }

    public static ErrorResponse of(int status, String code, String message, String path, List<FieldError> errors) {
        return new ErrorResponse(Instant.now(), status, code, message, path, errors);
    }
}