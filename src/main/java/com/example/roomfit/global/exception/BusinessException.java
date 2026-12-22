package com.example.roomfit.global.exception;

// API 오류 처리
public class BusinessException extends RuntimeException {
        public BusinessException(String message){
            super(message);
        }
}
