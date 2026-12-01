package com.codeit.restdemo.common;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;

/**
 * 모든 컨트롤러의 예외를 한 곳에서 응답으로 바꿉니다.
 * ResponseEntityExceptionHandler를 상속하면 Spring이 이미 다루는 예외(415, 405 등)의 처리도 이어받습니다.
 */
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /** 404: 없는 리소스 */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ErrorResponse.of(404, "RESOURCE_NOT_FOUND", e.getMessage(), request.getRequestURI()));
    }

    /** 400: 경로 변수나 @RequestParam의 타입이 맞지 않을 때 (예: /articles/abc) */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException e,
                                                            HttpServletRequest request) {
        String message = "'" + e.getName() + "' 값이 올바르지 않습니다: " + e.getValue();
        return ResponseEntity.badRequest()
                .body(ErrorResponse.of(400, "INVALID_PARAMETER", message, request.getRequestURI()));
    }

    /** 500: 마지막 그물. 원인은 로그로 남기고, 클라이언트에는 내부 사정을 알리지 않습니다. */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpected(Exception e, HttpServletRequest request) {
        log.error("처리하지 못한 예외", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ErrorResponse.of(500, "INTERNAL_ERROR", "서버에서 문제가 발생했습니다", request.getRequestURI()));
    }

    /** 400: @Valid 검증 실패. 어떤 필드가 왜 틀렸는지 함께 내려 줍니다. */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException e,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {
        List<ErrorResponse.FieldError> errors = e.getBindingResult().getFieldErrors().stream()
                .map(f -> new ErrorResponse.FieldError(f.getField(), f.getRejectedValue(), f.getDefaultMessage()))
                .toList();
        ErrorResponse body = ErrorResponse.of(400, "VALIDATION_FAILED", "요청 값이 올바르지 않습니다",
                path(request), errors);
        return ResponseEntity.badRequest().body(body);
    }

    /** 400: 본문 JSON이 깨졌을 때 */
    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException e,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {
        ErrorResponse body = ErrorResponse.of(400, "MALFORMED_BODY", "요청 본문을 읽을 수 없습니다", path(request));
        return ResponseEntity.badRequest().body(body);
    }

    /** 400: 필수 쿼리 파라미터 누락 */
    @Override
    protected ResponseEntity<Object> handleMissingServletRequestParameter(MissingServletRequestParameterException e,
                                                                          HttpHeaders headers,
                                                                          HttpStatusCode status,
                                                                          WebRequest request) {
        ErrorResponse body = ErrorResponse.of(400, "MISSING_PARAMETER",
                "'" + e.getParameterName() + "' 파라미터가 필요합니다", path(request));
        return ResponseEntity.badRequest().body(body);
    }

    /** 405: 지원하지 않는 메서드. Allow 헤더로 쓸 수 있는 메서드를 알려 줍니다. */
    @Override
    protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException e,
                                                                         HttpHeaders headers,
                                                                         HttpStatusCode status,
                                                                         WebRequest request) {
        ErrorResponse body = ErrorResponse.of(405, "METHOD_NOT_ALLOWED",
                e.getMethod() + " 메서드는 이 경로에서 지원하지 않습니다", path(request));
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).headers(headers).body(body);
    }

    private String path(WebRequest request) {
        return request.getDescription(false).replace("uri=", "");
    }
}