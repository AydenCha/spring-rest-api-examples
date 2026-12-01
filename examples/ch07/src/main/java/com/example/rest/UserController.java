package com.example.rest;

import java.net.URI;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.HttpStatus;
import java.util.Optional;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ResponseEntity 활용: 리소스 생성 및 헤더 제어
    @PostMapping
    public ResponseEntity<UserDto> create(@RequestBody CreateUserDto dto) {
        // 1. 비즈니스 로직 수행 (예제에서는 서비스가 정해진 값을 돌려줌)
        UserDto saved = userService.create(dto);

        // 2. 생성된 리소스에 접근할 수 있는 URI 생성 (Location 헤더용)
        //    fromCurrentRequest(): 지금 요청의 주소 http://localhost:8080/api/users 에서 출발
        //    path("/{id}"): 뒤에 /{id} 자리를 붙임
        //    buildAndExpand(7): {id} 자리에 7을 채움 -> http://localhost:8080/api/users/7
        //    toUri(): java.net.URI 객체로 바꿈
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();

        // 3. 201 Created 상태 코드와 함께 헤더 및 본문 설정
        return ResponseEntity.created(location)                          // 201 + Location 헤더
                .header("X-Request-ID", UUID.randomUUID().toString())   // 요청 추적용 ID 헤더 (값은 매번 다름)
                .body(saved);                                            // JSON으로 바뀔 본문 데이터
    }
    // ResponseEntity<?>: 찾으면 UserDto, 못 찾으면 Map으로 본문 타입이 달라지므로 와일드카드(?)를 씀
    @GetMapping("/{id}")
    public ResponseEntity<?> find(@PathVariable Long id) {
        Optional<UserDto> found = userService.findById(id); // 있을 수도 없을 수도 있는 결과

        if (found.isPresent()) {
            return ResponseEntity.ok(found.get()); // 200 OK + {"id":7,"username":"alice"}
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND) // 404 + {"error":"사용자를 찾을 수 없습니다."}
                .body(Map.of("error", "사용자를 찾을 수 없습니다."));
    }
}
