package com.codeit.restdemo.product;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

// 1장 캐시 예제용 서비스: 데이터베이스 대신 정해 둔 상품 하나를 돌려준다.
@Service
public class ProductService {

    public Product findById(Long id) {
        if (id != 1L) {
            return null;
        }
        return new Product(1L, "키보드", LocalDateTime.of(2026, 1, 1, 10, 0));
    }
}
