package com.example.roomfit.review.service;

import com.example.roomfit.global.exception.BusinessException;
import com.example.roomfit.member.entity.Member;
import com.example.roomfit.member.service.MemberService;
import com.example.roomfit.product.entity.Product;
import com.example.roomfit.product.service.ShopService;
import com.example.roomfit.review.entity.ProductReview;
import com.example.roomfit.review.repository.ProductReviewRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ProductReviewRepository productReviewRepository;
    private final MemberService memberService;
    private final ShopService shopService;

    @Transactional
    public void addReview(Long memberId, Long productId, int rating, String content) {
        if (rating < 1 || rating > 5) {
            throw new BusinessException("평점은 1~5 사이입니다.");
        }
        Product product = shopService.getProduct(productId);
        if (!product.isOnSale()) throw new BusinessException("판매가 중지된 상품입니다.");
        Member member = memberService.findById(memberId);
        if (productReviewRepository.findByProductIdAndMemberId(productId, memberId).isPresent()) {
            throw new BusinessException("이미 리뷰를 작성했습니다.");
        }
        productReviewRepository.save(ProductReview.builder()
                .product(product)
                .member(member)
                .rating(rating)
                .content(content)
                .build());
        recalculateRating(product);
    }
    private void recalculateRating(Product product) {
        List<ProductReview> reviews = productReviewRepository.findByProductIdOrderByCreatedAtDesc(product.getId());
        // 해당상품 리뷰 전체조회
        double avg = reviews.stream().mapToInt(ProductReview::getRating).average().orElse(0);
        product.setAvgRating(avg); //평균평점
        product.setReviewCount(reviews.size()); //리뷰수
    }
    // 리뷰 목록
    public List<ProductReview> getReviews(Long productId) {
        return productReviewRepository.findByProductIdOrderByCreatedAtDesc(productId);
    }

}
