package com.example.rest;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserResponseDto {

    @JsonProperty("user_id") // JSON 키 이름을 스네이크 케이스로 변경
    private Long id;

    private String username;

    @JsonInclude(JsonInclude.Include.NON_NULL) // null이면 키를 빼고 보냄
    private String email;

    @JsonIgnore // JSON에 넣지 않음
    private String password;

    @JsonFormat(pattern = "yyyy-MM-dd") // 날짜 형식 고정
    private LocalDate birthDate;
}
