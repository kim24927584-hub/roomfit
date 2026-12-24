package com.example.roomfit.member.dto;

import com.example.roomfit.member.entity.Gender;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

// 요청 또는 응답 데이터 구조
@Getter
@Setter
public class MemberRegisterDto {
    @NotBlank(message = "아이디를 입력하세요.")
    @Size(min = 4, max = 50, message = "아이디는 4~50자입니다.")
    @Schema(description = "회원 로그인 아이디",example = "user_id")
    private String loginId;

    @NotBlank(message = "비밀번호를 입력하세요.")
    @Size(min = 4, max = 100)
    @Schema(description = "회원 로그인 비밀번호",example = "password123!")
    private String password;

    @NotBlank
    @Schema(description = "회원 로그인 비밀번호 확인",example = "password123!")
    private String passwordConfirm;

    @NotBlank
    @Schema(description = "회원 이름",example = "테스트용 이름")
    private String name;

    @NotBlank
    @Schema(description = "회원 닉네임",example = "테스트용 닉네임")
    private String nickname;

    @NotBlank
    @Email
    @Schema(description = "회원 이메일",example = "test@gmail.com")
    private String email;

    @Pattern(
            regexp = "^010-\\d{4}-\\d{4}$",
            message = "전화번호 형식이 올바르지 않습니다."
    )
    @Schema(description = "회원 전화번호",example = "010-1234-5678")
    private String phone;

    @Schema(description = "회원 성별",example = "M")
    private Gender gender;
}
