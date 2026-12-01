package com.example.rest;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE) // 외부 생성 방지
public class ApiResponse<T> {

    private boolean success; // true: 정상 처리, false: 에러 발생
    private String message;  // 사용자에게 보여 줄 안내 문구
    private T data;          // 실제 비즈니스 데이터 (성공 시에만 포함)

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") // 출력 형식 고정
    private LocalDateTime timestamp; // 응답이 생성된 서버 시간

    private ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, "요청이 성공적으로 처리되었습니다.", data);
    }

    public static <T> ApiResponse<T> failure(String message) {
        return new ApiResponse<>(false, message, null);
    }
}
