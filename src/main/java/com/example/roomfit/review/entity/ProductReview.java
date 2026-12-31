package com.example.roomfit.review.entity;

import com.example.roomfit.global.exception.BusinessException;
import com.example.roomfit.member.entity.Member;
import com.example.roomfit.product.entity.Product;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
        name = "product_reviews",

        // 상품 ID와 회원 ID 조합에 UNIQUE 제약조건 설정
        // 동일한 회원이 같은 상품에 여러 개의 리뷰를 작성하는 것을 방지
        uniqueConstraints = @UniqueConstraint(
                name = "uk_product_reviews_product_member",
                columnNames = {"product_id", "member_id"}
        )
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProductReview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 리뷰 작성 대상 상품
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "product_id",
            nullable = false,
            updatable = false
    )
    private Product product;

    // 리뷰를 작성한 회원
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "member_id",
            nullable = false,
            updatable = false
    )
    private Member member;

    // 회원이 상품에 부여한 평점
    @Min(value = 1, message = "평점은 1점 이상이어야 합니다.")
    @Max(value = 5, message = "평점은 5점 이하여야 합니다.")
    @Column(nullable = false)
    private int rating;

    // 회원이 작성한 상품 후기 내용
    @Size(max = 1000, message = "리뷰 내용은 1000자 이하여야 합니다.")
    @Column(columnDefinition = "TEXT")
    private String content;


    // 리뷰 최초 작성 시간
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // 리뷰 마지막 수정 시간
    @Column
    private LocalDateTime updatedAt;


    //새로운 상품 리뷰 생성
    @Builder
    private ProductReview(
            Product product,
            Member member,
            int rating,
            String content
    ) {

        // 상품 정보가 존재하는지 확인
        if (product == null) {
            throw new BusinessException("상품 정보가 필요합니다.");
        }
        // 작성자 정보가 존재하는지 확인
        if (member == null) {
            throw new BusinessException("회원 정보가 필요합니다.");
        }
        // 평점과 후기 내용 유효성 검증
        validateReview(rating, content);

        // 리뷰 기본 정보 설정
        this.product = product;
        this.member = member;
        this.rating = rating;
        this.content = content;

        // 리뷰 최초 작성 시간 설정
        this.createdAt = LocalDateTime.now();
    }

    // 상품 리뷰의 평점 및 후기 내용 수정
    public void updateReview(int rating, String content) {

        // 변경할 평점과 후기 내용 유효성 검증
        validateReview(rating, content);
        // 리뷰 평점 변경
        this.rating = rating;
        // 리뷰 후기 내용 변경
        this.content = content;
        // 마지막 수정 시간을 현재 시간으로 갱신
        this.updatedAt = LocalDateTime.now();
    }

    //리뷰 등록 및 수정 시 공통으로 사용하는 유효성 검증
    private void validateReview(int rating, String content) {
        // 평점이 1점 미만이거나 5점을 초과하는 경우 예외 발생
        if (rating < 1 || rating > 5) {
            throw new BusinessException("평점은 1점 이상 5점 이하여야 합니다.");
        }
        // 후기 내용이 존재하면서 1,000자를 초과하는 경우 예외 발생
        if (content != null && content.length() > 1000) {
            throw new BusinessException("리뷰 내용은 1000자 이하여야 합니다.");
        }
    }
}