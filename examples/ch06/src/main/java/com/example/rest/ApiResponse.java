package com.example.rest;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ApiResponse<T> {
    private boolean success; // 성공 여부
    private T data;          // 성공했을 때의 데이터
    private ApiError error;  // 실패했을 때의 오류 정보

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, data, null);
    }

    public static ApiResponse<Void> error(ApiError error) {
        return new ApiResponse<>(false, null, error);
    }
}
