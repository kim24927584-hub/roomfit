package com.example.roomfit.auth.controller;

import com.example.roomfit.auth.dto.FindIdRequest;
import com.example.roomfit.member.dto.MemberRegisterDto;
import com.example.roomfit.auth.dto.ResetRequest;
import com.example.roomfit.global.config.SecurityConfig;
import com.example.roomfit.member.entity.Member;
import com.example.roomfit.member.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// 요청을 검증하고 서비스에 위임하는 API
@Tag(name = "01 인증")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final MemberService memberService;

    public AuthController(MemberService memberService) {
        this.memberService = memberService;
    }

    @Operation(summary = "현재 회원 조회")
    @GetMapping("/me")
    public Map<String, Object> me(@Parameter(hidden = true) @AuthenticationPrincipal Member member) {
        if (member == null) {
            return null;
        }
        // 로그인한 회원의 PK를 이용하여 DB에서 최신 회원 정보 조회
        Member latestMember = memberService.findById(member.getId());

        // 최신 회원 정보를 응답 데이터로 변환하여 반환
        return SecurityConfig.memberBody(latestMember);
    }

    @Operation(summary = "회원가입")
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> register(@Valid @RequestBody MemberRegisterDto form) {
        memberService.register(form);
        return Map.of("message", "회원가입이 완료되었습니다.");
    }

    @Operation(summary = "아이디 찾기")
    @PostMapping("/find-id")
    public Map<String, String> findId(@Valid @RequestBody FindIdRequest body) {
        String loginId = memberService.findLoginId(body.name(), body.email());
        return Map.of("loginId", loginId);
    }

    @Operation(summary = "비밀번호 재설정")
    @PostMapping("/find-pw")
    public Map<String, String> findPw(@Valid @RequestBody ResetRequest body) {
        memberService.resetPassword(body.loginId(), body.email(), body.newPassword());
        return Map.of("message", "비밀번호가 변경되었습니다.");
    }

}
