package com.example.roomfit.profile.entity;

import com.example.roomfit.interior.entity.InteriorStyle;
import com.example.roomfit.member.entity.Member;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.*;

@Entity
@Table(name = "user_profiles")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    // 회원 한 명당 프로필 한 개
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false, unique = true)
    @NotNull
    private Member member;

    // 방 크기 (평 단위)
    @NotNull
    @DecimalMin(value = "0.1", message = "방 크기는 0보다 커야 합니다.")
    @Digits(integer = 3, fraction = 1)
    @Column(nullable = false, precision = 4, scale = 1)
    private BigDecimal roomSize;

    // 인테리어 예산 (원 단위)
    @NotNull
    @PositiveOrZero(message = "예산은 0원 이상이어야 합니다.")
    @Column(nullable = false)
    private Integer budget;

    // 선호 인테리어 스타일
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private InteriorStyle preferredStyle;

    // 생활패턴
    @Size(max = 50, message = "생활패턴은 50자 이하여야 합니다.")
    @Column(length = 50)
    private String lifestyle;

    // 기존 가구 보유 여부
    @Builder.Default
    @Column(nullable = false)
    private boolean hasFurniture = false;

    // 수면패턴
    @Size(max = 20, message = "수면패턴은 20자 이하여야 합니다.")
    @Column(length = 20)
    private String sleepPattern;

    // 프로필 최종 수정 시간
    @Setter(AccessLevel.NONE)
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // 최초 저장 및 수정 시 시간 자동 설정
    @PrePersist
    @PreUpdate
    private void updateTimestamp() {
        this.updatedAt = LocalDateTime.now();
    }
}