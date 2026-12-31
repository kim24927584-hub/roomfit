package com.example.roomfit.product.controller;

import com.example.roomfit.global.dto.ApiViews;
import com.example.roomfit.member.entity.Member;
import com.example.roomfit.product.service.ShopService;
import com.example.roomfit.review.service.ReviewService;
import com.example.roomfit.wishlist.service.WishlistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "04 상품")
@RestController
@RequestMapping("/api/shop")
@RequiredArgsConstructor
public class ProductController {
    private final ShopService shopService;
    private final WishlistService wishlistService;
    private final ReviewService reviewService;

    @Operation(summary = "판매 상품 목록")
    @GetMapping
    public List<ApiViews.ProductBody> list() {
        return shopService.listAll().stream().map(ApiViews::product).toList();
    }

    @Operation(summary = "상품 상세")
    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public ApiViews.ShopDetail detail(@PathVariable("id") Long id, @Parameter(hidden = true) @AuthenticationPrincipal Member member) {
        boolean wished = member != null && wishlistService.isWished(member.getId(), id);
        return new ApiViews.ShopDetail(
                ApiViews.product(shopService.getProduct(id)),
                reviewService.getReviews(id).stream().map(ApiViews::review).toList(),
                wished);
    }
}
