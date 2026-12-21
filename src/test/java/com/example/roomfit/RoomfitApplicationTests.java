package com.example.roomfit;

import com.example.roomfit.member.repository.MemberRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import static org.junit.jupiter.api.Assertions.assertFalse;

// 테스트는 로컬 MySQL에 연결하지 않습니다.
@SpringBootTest
@ActiveProfiles("dev")
class RoomfitApplicationTests {
	@Test
	void emptyDatabaseHasNoMember(@Autowired MemberRepository service) {
		assertFalse(service.existsByLoginId("roomfit-test"));
	}
}
