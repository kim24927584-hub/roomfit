package com.example.roomfit.cart.service;

import com.example.roomfit.cart.entity.Cart;
import com.example.roomfit.cart.entity.CartItem;
import com.example.roomfit.cart.repository.CartRepository;
import com.example.roomfit.global.exception.BusinessException;
import com.example.roomfit.global.exception.ResourceNotFoundException;
import com.example.roomfit.member.entity.Member;
import com.example.roomfit.member.service.MemberService;
import com.example.roomfit.product.entity.Product;
import com.example.roomfit.product.service.ShopService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 업무 규칙과 트랜잭션 처리
@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final MemberService memberService;
    private final ShopService shopService;

    @Transactional
    public Cart getOrCreateCart(Long memberId) {
        return cartRepository.findByMemberId(memberId).orElseGet(() -> {
            Member member = memberService.findById(memberId);
            return cartRepository.save(Cart.builder().member(member).build());
        });
    }

    @Transactional
    public void addToCart(Long memberId, Long productId, int quantity) {
        if (quantity < 1) {
            throw new BusinessException("수량은 1개 이상이어야 합니다.");
        }
        Product product = shopService.getProduct(productId);
        if (!product.isOnSale()) {
            throw new BusinessException("판매가 중지된 상품입니다.");
        }
        Cart cart = getOrCreateCart(memberId);
        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .orElse(null);
        // 누적 수량으로 재고를 확인하며 int 오버플로도 방지
        long newQuantity = (item == null ? 0L : item.getQuantity()) + quantity;
        if (newQuantity > product.getStock()) {
            throw new BusinessException("상품 재고를 초과할 수 없습니다.");
        }
        if (item == null) {
            cart.getItems().add(CartItem.builder()
                    .cart(cart)
                    .product(product)
                    .quantity(quantity)
                    .build());
        } else {
            item.setQuantity((int) newQuantity);
        }
    }

    @Transactional
    public void updateCartQuantity(Long memberId, Long productId, int quantity) {
        if (quantity < 1) {
            throw new BusinessException("수량은 1개 이상이어야 합니다.");
        }
        // 로그인한 회원의 장바구니 안에서만 상품 조회
        Cart cart = cartRepository.findWithItemsByMemberId(memberId)
                .orElseThrow(() -> new ResourceNotFoundException("장바구니에 해당 상품이 없습니다."));
        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("장바구니에 해당 상품이 없습니다."));
        Product product = item.getProduct();
        // 판매 중지 상품은 수량 증가 금지 (감소/삭제는 허용)
        if (quantity > item.getQuantity() && !product.isOnSale()) {
            throw new BusinessException("판매가 중지된 상품입니다.");
        }
        if (quantity > product.getStock()) {
            throw new BusinessException("상품 재고를 초과할 수 없습니다.");
        }
        item.setQuantity(quantity);
    }

    @Transactional
    public void removeCartItem(Long memberId, Long productId) {
        Cart cart = cartRepository.findWithItemsByMemberId(memberId)
                .orElseThrow(() -> new ResourceNotFoundException("장바구니에 해당 상품이 없습니다."));
        boolean removed = cart.getItems().removeIf(
                item -> item.getProduct().getId().equals(productId)
        );
        if (!removed) {
            throw new ResourceNotFoundException("장바구니에 해당 상품이 없습니다.");
        }
    }

    // 상품 전체 삭제
    @Transactional
    public void clearCart(Long memberId) {
        // 장바구니가 없는 회원은 이미 비어 있는 상태이므로 정상 처리
        cartRepository.findWithItemsByMemberId(memberId)
                .ifPresent(cart -> cart.getItems().clear());
    }

    @Transactional
    public Cart getCartWithItems(Long memberId) {
        return cartRepository.findWithItemsByMemberId(memberId)
                .orElseGet(() -> getOrCreateCart(memberId));
    }
}
