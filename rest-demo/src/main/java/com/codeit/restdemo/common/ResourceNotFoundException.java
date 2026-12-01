package com.codeit.restdemo.common;

/**
 * 도메인 계층에서 던지는 예외. HTTP를 모릅니다.
 * 상태 코드로 바꾸는 일은 @RestControllerAdvice가 합니다.
 */
public class ResourceNotFoundException extends RuntimeException {

    private final String resource;
    private final Object id;

    public ResourceNotFoundException(String resource, Object id) {
        super(resource + " " + id + " 을(를) 찾을 수 없습니다");
        this.resource = resource;
        this.id = id;
    }

    public String getResource() { return resource; }
    public Object getId() { return id; }
}