package com.example.roomfit.member.controller;

import com.example.roomfit.member.dto.MemberRequestDto;
import com.example.roomfit.member.dto.MemberResponseDto;
import com.example.roomfit.member.entity.Member;
import com.example.roomfit.member.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// 요청을 검증하고 서비스에 위임하는 API
@Tag(name = "02 회원")
@RestController
@RequestMapping("/api/member")
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @Operation(summary = "회원 정보 수정")
    @PostMapping("/edit")
    public MemberResponseDto edit(@Parameter(hidden = true) @AuthenticationPrincipal Member member, @Valid @RequestBody MemberRequestDto body) {
        memberService.updateMember(member.getId(), body.nickname(), body.phone(), body.gender());
        return new MemberResponseDto("회원정보가 수정되었습니다.");
    }

    @Operation(summary = "회원탈퇴")
    @PostMapping("/withdraw")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void withdraw(@Parameter(hidden = true) @AuthenticationPrincipal Member member, jakarta.servlet.http.HttpServletRequest request) {
        memberService.withdraw(member.getId());
        request.getSession().invalidate();
    }
}
