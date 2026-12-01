package com.example.rest;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ValidationError {
    private String field;  // 문제가 된 항목 이름
    private String reason; // 이유
}
