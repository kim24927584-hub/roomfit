package com.example.roomfit.member.dto;

import com.example.roomfit.member.entity.Gender;

// 회원 정보 수정 요청 DTO
public record MemberRequestDto(
        String nickname,
        String phone,
        Gender gender

){
}