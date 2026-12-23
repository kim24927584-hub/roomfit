package com.example.roomfit.profile.controller;

import com.example.roomfit.global.dto.ApiViews;
import com.example.roomfit.member.entity.Member;
import com.example.roomfit.profile.dto.ProfileFormDto;
import com.example.roomfit.profile.service.UserProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// 요청을 검증하고 서비스에 위임하는 API
@Tag(name = "03 취향 프로필")
@RestController
@RequestMapping("/api/member")
@RequiredArgsConstructor
public class ProfileController {
    private final UserProfileService userProfileService;

    @Operation(summary = "프로필조회")
    @GetMapping("/profile")
    @Transactional(readOnly = true)
    public ApiViews.ProfileBody profile(@Parameter(hidden = true) @AuthenticationPrincipal Member member) {
        return ApiViews.profile(userProfileService.findByMemberId(member.getId()));
    }

    @Operation(summary = "프로필저장")
    @PostMapping("/profile")
    public ApiViews.ProfileBody saveProfile(
            @Parameter(hidden = true) @AuthenticationPrincipal Member member,
            @Valid @RequestBody ProfileFormDto form) {
        userProfileService.saveOrUpdate(member.getId(), form);
        return ApiViews.profile(userProfileService.findByMemberId(member.getId()));
    }

}
