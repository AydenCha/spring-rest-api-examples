package com.example.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    @PostMapping("/custom-status")
    public ResponseEntity<ApiResponse<String>> customStatus() {
        ApiResponse<String> body = ApiResponse.success("요청이 정상적으로 처리되었습니다.");
        return ResponseEntity.status(HttpStatus.CREATED)
                             .header("X-Custom-Header", "CustomValue")
                             .body(body);
    }
}
