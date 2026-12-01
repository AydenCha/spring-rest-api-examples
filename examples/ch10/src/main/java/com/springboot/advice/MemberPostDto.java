package com.springboot.advice;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record MemberPostDto(
        @NotBlank(message = "이름은 비워 둘 수 없습니다")
        String name,

        @NotBlank(message = "이메일은 비워 둘 수 없습니다")
        @Email(message = "이메일 형식이 아닙니다")
        String email) {
}
