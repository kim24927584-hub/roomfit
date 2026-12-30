package com.example.roomfit.cart.repository;

import com.example.roomfit.cart.entity.Cart;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {

    // 회원 PK를 기준으로 장바구니 조회
    Optional<Cart> findByMemberId(Long memberId);

    // 회원 PK를 기준으로 장바구니와 연관 상품 정보 조회
    // 지정된 연관 데이터를 즉시 로딩하여 추가 SQL 실행 감소
    @EntityGraph(attributePaths = {"items", "items.product"})
    Optional<Cart> findWithItemsByMemberId(Long memberId);
}