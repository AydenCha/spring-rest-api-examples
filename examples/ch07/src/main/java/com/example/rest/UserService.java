package com.example.rest;

import java.util.Optional;
import org.springframework.stereotype.Service;

// 연습용 서비스: DB 대신 정해진 값을 돌려준다
@Service
public class UserService {

    // 저장했다고 치고 id 7을 붙여 돌려준다
    public UserDto create(CreateUserDto dto) {
        return new UserDto(7L, dto.getUsername());
    }

    // id가 7이면 사용자가 있고, 아니면 빈 Optional
    public Optional<UserDto> findById(Long id) {
        if (id == 7L) {
            return Optional.of(new UserDto(7L, "alice"));
        }
        return Optional.empty();
    }
}
