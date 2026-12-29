package com.example.roomfit.member.service;

import com.example.roomfit.member.dto.MemberRegisterDto;
import com.example.roomfit.global.exception.BusinessException;
import com.example.roomfit.global.exception.ResourceNotFoundException;
import com.example.roomfit.member.entity.Gender;
import com.example.roomfit.member.entity.Member;
import com.example.roomfit.member.entity.MemberStatus;
import com.example.roomfit.member.entity.Role;
import com.example.roomfit.member.repository.MemberRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 업무 규칙과 트랜잭션 처리
@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final org.springframework.core.env.Environment environment;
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

    public Member findById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("회원을 찾을 수 없습니다."));
    }
    public String findLoginId(String name, String email) {
        return memberRepository.findByNameAndEmail(name, email)
                .map(Member::getLoginId)
                .orElseThrow(() -> new ResourceNotFoundException("일치하는 회원 정보가 없습니다."));
    }

    @Transactional
    public void resetPassword(String loginId, String email, String newPassword){
        if (!environment.matchesProfiles("dev", "mysql")) {
            throw new BusinessException("비밀번호 재설정 오류입니다.");
        }
        Member member = memberRepository.findByLoginId(loginId)
                .filter(m -> m.getEmail().equals(email))
                .orElseThrow(()->new ResourceNotFoundException("일치하는 정보가 없습니다."));
        if (member.getRole() == Role.ADMIN) throw new BusinessException("관리자는 별도 절차가 필요합니다.");
        member.setPassword(passwordEncoder.encode(newPassword));
    }

    @Transactional
    public void updateMember(Long memberId, String nickname, String phone, Gender gender) {
        // DB에서 기존 회원 정보 조회
        Member member = findById(memberId);
        if (nickname != null && !nickname.isBlank()) {
            member.setNickname(nickname);
        }
        if (phone != null && !phone.isBlank()) {
            member.setPhone(phone);
        }
        if (gender != null) {
            member.setGender(gender);
        }
        member.setUpdatedAt(LocalDateTime.now());
    }
    @Transactional
    public void withdraw(Long memberId) {
        Member member = findById(memberId);
        member.setStatus(MemberStatus.WITHDRAWN);
        member.setWithdrawnAt(LocalDateTime.now());
    }

}
