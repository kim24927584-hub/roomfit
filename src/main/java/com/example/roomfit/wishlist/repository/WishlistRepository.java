package com.example.roomfit.wishlist.repository;

import com.example.roomfit.wishlist.entity.Wishlist;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

    // 상품 찜 여부 확인
    boolean existsByMemberIdAndProductId(Long memberId, Long productId);

    // 회원의 상품 찜 데이터 조회
    Optional<Wishlist> findByMemberIdAndProductId(
            Long memberId,
            Long productId
    );

    // 회원의 전체 찜 목록 조회
    @EntityGraph(attributePaths = {"product"})
    List<Wishlist> findByMemberIdOrderByCreatedAtDesc(Long memberId);

}