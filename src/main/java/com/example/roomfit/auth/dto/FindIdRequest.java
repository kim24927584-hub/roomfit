package com.example.roomfit.auth.dto;

import jakarta.validation.constraints.*;

// 회원 가입 때 사용한 이름과 이메일입니다.
// 요청 또는 응답 데이터 구조
public record FindIdRequest(@NotBlank String name, @Email @NotBlank String email) {}
