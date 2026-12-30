package com.example.roomfit.cart.controller;

import com.example.roomfit.cart.dto.CartUpdateRequest;
import com.example.roomfit.cart.service.CartService;
import com.example.roomfit.global.dto.ApiViews;
import com.example.roomfit.member.entity.Member;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "05 장바구니")
@RestController
@RequestMapping("/api/shop")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @Operation(summary = "장바구니조회")
    @GetMapping("/cart")
    @Transactional
    public ApiViews.CartBody cart(@Parameter(hidden = true) @AuthenticationPrincipal Member member) {
        return ApiViews.cart(cartService.getCartWithItems(member.getId()));
    }

    @Operation(summary = "상품 담기")
    @PostMapping("/{id}/cart")
    public Map<String, String> addCart(@PathVariable("id") Long id, @Parameter(hidden = true) @AuthenticationPrincipal Member member) {
        cartService.addToCart(member.getId(), id, 1);
        return Map.of("message", "장바구니에 담았습니다.");
    }

    @Operation(summary = "장바구니 상품 수량 변경")
    @PatchMapping("/cart/{productId}")
    public Map<String, String> updateCartQuantity(
            @PathVariable("productId") Long productId,
            @Parameter(hidden = true) @AuthenticationPrincipal Member member,
            @Valid @RequestBody CartUpdateRequest request) {

        cartService.updateCartQuantity(member.getId(), productId, request.quantity());
        return Map.of("message", "상품 수량을 변경했습니다.");
    }

    @Operation(summary = "장바구니 상품 개별 삭제")
    @DeleteMapping("/cart/{productId}")
    public Map<String, String> removeCartItem(
            @PathVariable("productId") Long productId,
            @Parameter(hidden = true) @AuthenticationPrincipal Member member) {

        cartService.removeCartItem(member.getId(), productId);
        return Map.of("message", "장바구니 상품을 삭제했습니다.");
    }

    // STEP 84: 전체 상품 삭제 API
    @Operation(summary = "장바구니 전체 비우기")
    @DeleteMapping("/cart")
    public Map<String, String> clearCart(
            @Parameter(hidden = true) @AuthenticationPrincipal Member member) {

        cartService.clearCart(member.getId());
        return Map.of("message", "장바구니를 비웠습니다.");
    }
}
