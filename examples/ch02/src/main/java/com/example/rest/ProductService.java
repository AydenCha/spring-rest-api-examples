package com.example.rest;

import org.springframework.stereotype.Service;

// 교안에서는 생략하는 연습용 서비스: DB 대신 정해 둔 값을 돌려준다.
@Service
public class ProductService {
    public ProductDto find(Long id) {
        return new ProductDto(id, "키보드", 39000);
    }
}
