package com.example.roomfit.review.repository;

import com.example.roomfit.review.entity.ProductReview;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductReviewRepository
        extends JpaRepository<ProductReview, Long> {

    // 상품의 전체 리뷰 목록 조회
    @EntityGraph(attributePaths = {"member"})
    List<ProductReview> findByProductIdOrderByCreatedAtDesc(Long productId);

    // 회원이 특정 상품에 작성한 리뷰 조회
    Optional<ProductReview> findByProductIdAndMemberId(
            Long productId,
            Long memberId
    );

    // 리뷰 작성 여부 확인
    boolean existsByProductIdAndMemberId(
            Long productId,
            Long memberId
    );

    //평균 평점 조회
    @Query("""
            SELECT COALESCE(AVG(r.rating), 0.0)
            FROM ProductReview r
            WHERE r.product.id = :productId
            """)
    double findAverageRatingByProductId(
            @Param("productId") Long productId
    );


    // 상품의 전체 리뷰 개수 조회
    long countByProductId(Long productId);
}