package com.example.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class OrderController {

    // GET /api/users/10/orders/77
    @GetMapping("/{userId}/orders/{orderId}")
    public OrderDto getOrder(
            @PathVariable("userId") Long userId,   // 10
            @PathVariable("orderId") Long orderId  // 77
    ) {
        // 예제라서 저장소 조회 대신 정해진 상품 이름을 넣어 돌려줍니다.
        return new OrderDto(userId, orderId, "키보드");
    }
}
