package com.example.roomfit.profile.service;

import com.example.roomfit.member.entity.Member;
import com.example.roomfit.member.service.MemberService;
import com.example.roomfit.profile.dto.ProfileFormDto;
import com.example.roomfit.profile.entity.UserProfile;
import com.example.roomfit.profile.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 업무 규칙과 트랜잭션 처리
@Service
@RequiredArgsConstructor
public class UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final MemberService memberService;

    @Transactional
    public void saveOrUpdate(Long memberId, ProfileFormDto dto) {
        Member member = memberService.findById(memberId); //멤버 조회
        UserProfile profile = userProfileRepository.findByMember_id(memberId)
                .orElse(UserProfile.builder().member(member).build());
        //member만 연결한 빈 UserProfile 생성
        profile.setRoomSize(dto.getRoomSize());
        profile.setBudget(dto.getBudget());
        profile.setPreferredStyle(dto.getPreferredStyle());
        profile.setLifestyle(dto.getLifestyle());
        profile.setHasFurniture(dto.isHasFurniture());
        profile.setSleepPattern(dto.getSleepPattern());
        userProfileRepository.save(profile);
    }//memberId로 회원 조회 - 기존 프로필 조회 - 있으면 수정 없으면 새객체 생성
    // - dto값 세팅 - 저장

    public UserProfile findByMemberId(Long memberId){
        return userProfileRepository.findByMember_id(memberId).orElse(null);
    }

}
