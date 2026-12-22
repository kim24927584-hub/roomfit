package com.example.roomfit.auth.dto;

import jakarta.validation.constraints.*;

// 개발용 비밀번호 재설정 폼입니다.
// 요청 또는 응답 데이터 구조
public record ResetRequest(@NotBlank String loginId, @NotBlank @Email String email,
                           @NotBlank @Size(min=4,max=72) String newPassword) {}
