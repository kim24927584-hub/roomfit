package com.example.roomfit.member.repository;

import com.example.roomfit.member.entity.Member;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

// 데이터 조회 및 저장 규칙
public interface MemberRepository extends JpaRepository<Member, Long> {
    Optional<Member> findByLoginId(String loginId);
    //1. 로그인 인증처리/ 회원 정보 조회
    boolean existsByLoginId(String loginId);
    //회원가입시 아이디 중복 확인
    boolean existsByEmail(String email);
    //회원가입시 이메일 중복확인
}
