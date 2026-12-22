package com.example.roomfit.member.dto;

import com.example.roomfit.member.entity.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// 회원정보 수정 요청에 필요한 값만 받습니다.
// 요청 또는 응답 데이터 구조
public record MemberRequestDto(@NotBlank @Size(max=50) String nickname,
                               @Size(max=20) String phone, Gender gender) {}
