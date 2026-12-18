package com.example.roomfit;

import com.example.roomfit.member.repository.MemberRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
@ActiveProfiles("dev")
class RoomfitApplicationTests {
	@Test
	void emptyDatabaseHasNoMember(
			@Autowired MemberRepository memberRepository
	) {

		// roomfit-test라는 로그인 아이디로 회원 조회
		// 회원이 존재하면 true, 회원이 존재하지 않으면 false
		// 정상동작시 false
		assertFalse(
				memberRepository
						.findByLoginId("roomfi	t-test")
						.isPresent()
		);
	}
}