package com.example.roomfit.global.dto;

import com.example.roomfit.profile.entity.UserProfile;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// 엔티티를 API 응답 DTO로 변환하는 공통 클래스
public final class ApiViews {

    private ApiViews() {
    }

    // 회원 프로필 응답 DTO
    public record ProfileBody(
            BigDecimal roomSize,
            Integer budget,
            String preferredStyle,
            String preferredStyleLabel,
            String lifestyle,
            boolean hasFurniture,
            String sleepPattern,
            LocalDateTime updatedAt
    ) {
    }

    // UserProfile 엔티티를 ProfileBody DTO로 변환
    public static ProfileBody profile(UserProfile profile) {
        if (profile == null) {
            return null;
        }

        return new ProfileBody(
                profile.getRoomSize(),
                profile.getBudget(),
                profile.getPreferredStyle().name(),
                profile.getPreferredStyle().getLabel(),
                profile.getLifestyle(),
                profile.isHasFurniture(),
                profile.getSleepPattern(),
                profile.getUpdatedAt()
        );
    }
}