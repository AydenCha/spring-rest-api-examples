package com.codeit.restdemo.ch05;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

// 5장 예제용 서비스: DB 대신 메모리(Map)에 저장합니다.
@Service
public class UserService {
    private final Map<Long, UserDto> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(); // 1, 2, 3... 번호 발급

    public UserDto findById(Long id) {
        UserDto user = store.get(id);
        if (user == null) {
            // 없는 id는 404 Not Found로 응답합니다(예외로 상태 코드를 정하는 방법은 10장).
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "사용자가 없습니다");
        }
        return user;
    }

    public UserDto save(UserRequest request) {
        UserDto saved = new UserDto(sequence.incrementAndGet(), request.username(), request.email());
        store.put(saved.id(), saved);
        return saved;
    }

    // 전체 교체: 요청에 없는 필드는 null이 됩니다.
    public UserDto replace(Long id, UserRequest request) {
        UserDto replaced = new UserDto(id, request.username(), request.email());
        store.put(id, replaced);
        return replaced;
    }

    // 부분 변경: email만 바꾸고 나머지는 그대로 둡니다.
    public UserDto updateEmail(Long id, String email) {
        UserDto old = findById(id);
        UserDto updated = new UserDto(id, old.username(), email);
        store.put(id, updated);
        return updated;
    }

    // 없는 id를 지워도 오류 없이 끝납니다. 몇 번을 보내도 결과 상태는 같습니다(멱등).
    public void remove(Long id) {
        store.remove(id);
    }
}
