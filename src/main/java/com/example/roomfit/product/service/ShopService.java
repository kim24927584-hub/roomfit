package com.example.roomfit.product.service;

import com.example.roomfit.global.exception.ResourceNotFoundException;
import com.example.roomfit.product.entity.Product;
import com.example.roomfit.product.repository.ProductRepository;
import com.example.roomfit.profile.entity.UserProfile;
import com.example.roomfit.profile.service.UserProfileService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// 업무 규칙과 트랜잭션 처리
@Service
@RequiredArgsConstructor
public class ShopService {
    private final ProductRepository productRepository;
    private final UserProfileService userProfileService;

    //쇼핑 목록
    public List<Product> listAll(){
        return productRepository.findByOnSaleTrueOrderByAvgRatingDesc();
    }

    //상품 상세
    public Product getProduct(Long id){
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("상품을 찾을 수 없습니다."));
    }
    //맞춤 소품 추천
    public List<Product> recommendProducts(Long memberId){
        UserProfile profile= userProfileService.findByMemberId(memberId);
        if (profile == null) {
            return productRepository.findByOnSaleTrueOrderByAvgRatingDesc().stream().limit(8).toList();
        }
        //분기1 - 프로필 없음
        //판매중 상품 전체 -> 평점순 -> 상위8개

        int maxPrice = (int) Math.min(Integer.MAX_VALUE, profile.getBudget() * 10000L);
        return  productRepository.findByOnSaleTrueAndStyleTagAndPriceLessThanEqualOrderByAvgRatingDesc(
                        profile.getPreferredStyle(),maxPrice)
                .stream()
                .limit(8)
                .toList();
        //분기 2 - 프로필있음
        // preferredStyle -같은 스타일 태그  budget() 예산 이하 (budget* 10000) 정렬 평점 높은 순
        // ex) budget = 150 (150만원) -> 150만원이하 선호 스타일 상품만 추천

    }

}
