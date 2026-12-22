package com.example.roomfit.global.exception;

// API 오류 처리
public class ResourceNotFoundException extends BusinessException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
