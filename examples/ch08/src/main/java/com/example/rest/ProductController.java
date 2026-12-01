package com.example.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    // GET /api/products?category=book&page=2&size=10
    @GetMapping
    public ProductSearchCondition search(
            @RequestParam(defaultValue = "all") String category, // ?category=book
            @RequestParam(defaultValue = "0") int page,          // ?page=2
            @RequestParam(defaultValue = "10") int size          // ?size=20
    ) {
        // 예제라서 상품을 찾는 대신 받은 검색 조건을 그대로 돌려줍니다.
        return new ProductSearchCondition(category, page, size);
    }
}
