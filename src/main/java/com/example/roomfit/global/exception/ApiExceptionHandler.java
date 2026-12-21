package com.example.roomfit.global.exception;

import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// API 오류 처리
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, String>> notFound(
            ResourceNotFoundException exception) {

        String message = exception.getMessage() == null
                ? "요청한 데이터를 찾을 수 없습니다."
                : exception.getMessage();

        return ResponseEntity.status(404)
                .body(Map.of("message", message));
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Map<String, String>> badRequest(BusinessException exception) {
        String message = exception.getMessage() == null ? "요청을 처리할 수 없습니다." : exception.getMessage();
        return ResponseEntity.badRequest().body(Map.of("message", message));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> invalid(MethodArgumentNotValidException exception) {
        String message = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getDefaultMessage() == null ? error.getField() : error.getDefaultMessage())
                .collect(Collectors.joining(" "));
        if (message.isBlank()) {
            message = "입력값을 확인해 주세요.";
        }
        return ResponseEntity.badRequest().body(Map.of("message", message));
    }
}
