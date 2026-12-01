package com.example.rest;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.Instant;

public record EventResponse(
        @JsonFormat(shape = JsonFormat.Shape.STRING) // 숫자 대신 문자열로 보냄
        Long id,

        Instant createdAt, // 기본 형식(ISO 8601, UTC)

        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssXXX", timezone = "Asia/Seoul") // 초 단위, 한국 시간
        Instant startsAt) {
}
