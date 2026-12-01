package com.codeit.restdemo.book;

import io.swagger.v3.oas.annotations.Operation;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    @Operation(summary = "도서 목록 조회", description = "등록된 모든 도서를 조회합니다.")
    @GetMapping
    public List<BookResponse> list() {
        return List.of(new BookResponse(1L, "토비의 스프링"), new BookResponse(2L, "클린 코드"));
    }

    @Operation(summary = "도서 상세 조회", description = "도서 ID로 상세 정보를 조회합니다.")
    @GetMapping("/{id}")
    public BookResponse detail(@PathVariable Long id) {
        return new BookResponse(id, "토비의 스프링");
    }
}
