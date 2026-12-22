package com.example.roomfit.member.service;

import com.example.roomfit.auth.dto.MemberRegisterDto;
import com.example.roomfit.global.exception.BusinessException;
import com.example.roomfit.member.entity.Member;
import com.example.roomfit.member.entity.MemberStatus;
import com.example.roomfit.member.entity.Role;
import com.example.roomfit.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 업무 규칙과 트랜잭션 처리
@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void register(MemberRegisterDto dto){
        if (!dto.getPassword().equals(dto.getPasswordConfirm())) {
            throw new BusinessException("비밀번호가 일치하지 않습니다.");
        }
        if (memberRepository.existsByLoginId(dto.getLoginId())) {
            throw new BusinessException("이미 사용 중인 아이디입니다.");
        }
        if (memberRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("이미 사용 중인 이메일입니다.");
        }

        Member member = Member.builder()
                .loginId(dto.getLoginId())
                .password(passwordEncoder.encode(dto.getPassword()))
                .name(dto.getName())
                .nickname(dto.getNickname())
                .email(dto.getEmail())
                .phone(dto.getPhone() != null ? dto.getPhone() : "")
                .gender(dto.getGender())
                .role(Role.USER)
                .status(MemberStatus.ACTIVE)
                .build();
        memberRepository.save(member);
    }
}
