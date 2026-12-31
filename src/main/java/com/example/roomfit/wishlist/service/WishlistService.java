package com.example.roomfit.wishlist.service;

import com.example.roomfit.global.exception.BusinessException;
import com.example.roomfit.member.entity.Member;
import com.example.roomfit.member.service.MemberService;
import com.example.roomfit.product.entity.Product;
import com.example.roomfit.product.service.ShopService;
import com.example.roomfit.wishlist.entity.Wishlist;
import com.example.roomfit.wishlist.repository.WishlistRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WishlistService {
    private final WishlistRepository wishlistRepository;
    private final MemberService memberService;
    private final ShopService shopService;


    /**
     * 상품 찜 등록 및 해제 (토글 방식)
     *
     * 이미 찜한 상품이면 기존 찜 데이터를 삭제하고,
     * 찜하지 않은 상품이면 새로운 찜 데이터를 저장한다.
     *
     * @param memberId 로그인한 회원의 PK
     * @param productId 찜 등록 또는 해제할 상품의 PK
     */
    @Transactional
    public void toggleWishlist(Long memberId, Long productId) {

        // 1. 회원 ID와 상품 ID를 기준으로 기존 찜 데이터 조회
        // 찜 데이터가 존재하지 않을 수도 있으므로 Optional 사용
        Optional<Wishlist> existing =
                wishlistRepository.findByMemberIdAndProductId(memberId, productId);

        // 2. 이미 찜한 상품인지 확인
        // isPresent()는 Optional 내부에 데이터가 존재하면 true 반환
        if (existing.isPresent()) {

            // 기존 찜 데이터를 가져와 DB에서 삭제 (찜 해제)
            // Wishlist 데이터만 삭제되고 회원과 상품 정보는 유지됨
            wishlistRepository.delete(existing.get());

            // 찜 해제가 완료되었으므로 메서드 종료
            // 아래의 찜 등록 로직이 실행되지 않도록 처리
            return;
        }

        // 3. 찜하지 않은 상품인 경우 회원 정보 조회
        // 존재하지 않는 회원이면 MemberService에서 예외 발생
        Member member = memberService.findById(memberId);

        // 4. 상품 ID를 기준으로 상품 정보 조회
        // 존재하지 않는 상품이면 ShopService에서 예외 발생
        Product product = shopService.getProduct(productId);

        // 5. 상품 판매 상태 확인
        // 판매가 중지된 상품은 새로 찜할 수 없음
        if (!product.isOnSale()) {
            throw new BusinessException("판매가 중지된 상품입니다.");
        }

        // 6. 새로운 Wishlist 객체를 생성하고 DB에 저장 (찜 등록)
        wishlistRepository.save(
                Wishlist.builder()
                        .member(member)   // 찜한 회원 정보 설정
                        .product(product) // 찜한 상품 정보 설정
                        .build()
        );

        // createdAt은 Wishlist 엔티티의 @Builder.Default 설정에 의해
        // 객체 생성 시 현재 날짜와 시간으로 자동 초기화됨
    }


    /**
     * 특정 상품의 찜 여부 확인
     *
     * 로그인한 회원이 해당 상품을 찜했는지 확인한다.
     * 상품 상세 페이지에서 찜 버튼의 활성화 상태를 표시할 때 사용한다.
     *
     * @param memberId 로그인한 회원의 PK
     * @param productId 찜 여부를 확인할 상품의 PK
     * @return 찜한 상품이면 true, 찜하지 않은 상품이면 false
     */
    @Transactional(readOnly = true)
    public boolean isWished(Long memberId, Long productId) {

        // 회원 ID와 상품 ID가 일치하는 찜 데이터의 존재 여부 확인
        // 실제 Wishlist 엔티티를 가져올 필요 없이 존재 여부만 반환
        return wishlistRepository.existsByMemberIdAndProductId(
                memberId,
                productId
        );
    }
}