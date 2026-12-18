package com.example.roomfit.member.auth.service;

import com.example.roomfit.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    // 회원 정보를 DB에서 조회
    private final MemberRepository memberRepository;
    // Spring Security가 로그인 인증 과정에서 호출하는 메서드
    @Override
    public UserDetails loadUserByUsername(String loginId)
            throws UsernameNotFoundException {
        // 사용자가 입력한 로그인 아이디로 회원 조회
        return memberRepository.findByLoginId(loginId)
                // 회원이 존재하면 Member 객체 반환
                // 회원이 존재하지 않으면 예외 발생
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "로그인 정보가 올바르지 않습니다."
                        )
                );
    }
}