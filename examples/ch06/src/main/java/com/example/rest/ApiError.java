package com.example.rest;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ApiError {
    private String code;                   // 오류 코드 (예: VALIDATION_ERROR)
    private String message;                // 사람이 읽을 설명
    private List<ValidationError> details; // 항목별 상세 오류
}
