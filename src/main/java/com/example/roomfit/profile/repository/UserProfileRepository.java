package com.example.roomfit.profile.repository;

import com.example.roomfit.profile.entity.UserProfile;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    // 회원 PK를 기준으로 프로필 조회
    Optional<UserProfile> findByMember_id(Long memberId);
    // 회원 프로필 존재 여부 확인
    boolean existsByMember_Id(Long memberId);
}