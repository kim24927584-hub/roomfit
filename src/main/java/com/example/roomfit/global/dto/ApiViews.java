package com.example.roomfit.global.dto;

import com.example.roomfit.cart.entity.Cart;
import com.example.roomfit.cart.entity.CartItem;
import com.example.roomfit.interior.entity.InteriorPost;
import com.example.roomfit.product.entity.Product;
import com.example.roomfit.profile.entity.UserProfile;
import org.springframework.data.domain.Page;
import com.example.roomfit.review.entity.ProductReview;
import java.time.LocalDateTime;

import java.math.BigDecimal;
import java.util.List;

// API 응답 DTO 변환 전용 클래스
public final class ApiViews {

    // 외부에서 객체 생성 방지
    private ApiViews() {
    }

    public record ProductBody(
            Long id,
            String name,
            int price,
            int stock,
            String styleTag,
            String styleLabel,
            String imagePath,
            double avgRating,
            int reviewCount,
            boolean onSale) {
    }
    // 리뷰 작성자의 회원 정보 중 닉네임만 프론트엔드에 전달
    public record ReviewBody(
            Long id,
            String authorNickname,  // 리뷰 작성자
            int rating,             // 상품 평점
            String content,         // 리뷰 내용
            LocalDateTime createdAt // 리뷰 작성 시간
    ) {
    }
    // 상품 정보, 리뷰 목록, 로그인 회원의 찜 여부를 하나로 묶어서 반환
    public record ShopDetail(
            ProductBody product,       // 상품 기본 정보
            List<ReviewBody> reviews,  // 해당 상품의 전체 리뷰 목록
            boolean wished             // 현재 로그인 회원의 찜 여부
    ) {
    }

    public record CartLine(Long productId, String name, int price, String imagePath, int quantity) {
    }

    public record CartBody(
            List<CartLine> items, // 장바구니 상품 목록
            long totalPrice       // 장바구니 전체 금액
    ) {
    }

    public record ProfileBody(
            BigDecimal roomSize,
            Integer budget,
            String preferredStyle,
            String preferredStyleLabel,
            String lifestyle,
            boolean hasFurniture,
            String sleepPattern) {
    }

    public static ProductBody product(Product product) {
        return new ProductBody(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStock(),
                product.getStyleTag().name(),
                product.getStyleTag().getLabel(),
                product.getDisplayImagePath(),
                product.getAvgRating(),
                product.getReviewCount(),
                product.isOnSale());
    }
    public static ReviewBody review(ProductReview review) {

        return new ReviewBody(
                review.getId(),                       // 리뷰 PK
                review.getMember().getNickname(),     // 작성자 닉네임
                review.getRating(),                   // 상품 평점
                review.getContent(),                  // 리뷰 내용
                review.getCreatedAt()                 // 리뷰 작성 시간
        );
    }
    public static CartBody cart(Cart cart) {
        // 장바구니 상품 목록
        List<CartLine> lines = cart.getItems()
                .stream()
                .map(ApiViews::line)
                .toList();
        // 상품별 가격과 수량을 곱한 후 전체 금액 합산
        // 곱셈 전에 long으로 변환하여 int 오버플로 방지
        long total = lines.stream()
                .mapToLong(line -> (long) line.price() * line.quantity())
                .sum();

        // 장바구니 상품 목록과 총금액 반환
        return new CartBody(lines, total);
    }

    private static CartLine line(CartItem item) {
        Product product = item.getProduct();
        return new CartLine(product.getId(), product.getName(), product.getPrice(), product.getDisplayImagePath(), item.getQuantity());
    }

    public static ProfileBody profile(UserProfile profile) {
        if (profile == null) {
            return null;
        }
        return new ProfileBody(
                profile.getRoomSize(),
                profile.getBudget(),
                profile.getPreferredStyle().name(),
                profile.getPreferredStyle().getLabel(),
                profile.getLifestyle(),
                profile.isHasFurniture(),
                profile.getSleepPattern());
    }

    // record-데이터를 저장하고 전달하기 위한 클래스를 간결하게 작성할 수 있도록 자바에서 제공하는 문법
    // 여러 종류의 데이터를 페이징하여 전달할 수 있도록
    // 제네릭 T 사용
    public record PageBody<T>(
            List<T> content, // 현재 페이지 게시글 목록
            int number, // 현재 페이지 벊
            int totalPages, // 현재 페이지 수
            long totalElements, // 전체 게시글 수
            boolean last // 마지막 페이지 여부
    ) {
        public static <T> PageBody<T> of(Page<T> page) {
            return new PageBody<>(page.getContent(), page.getNumber(), page.getTotalPages(), page.getTotalElements(), page.isLast());
        }
    }

    // 공통 선택 항목 응답 DTO
    public record Named(String name, String label) {
    }

    // 인테리어 게시글 상세 조회 응답 DTO
    public record PostDetail(
            PostCard post,
            String content,
            List<String> images,
//            List<CommentBody> comments,
            boolean liked) {
    }

    public record PostCard(
            Long id,
            String title,
            String style,
            String styleLabel,
            String thumbnailPath,
            BigDecimal roomSize,
            Integer budget,
            int viewCount,
            int likeCount,
            int commentCount,
            String authorNickname
    ){
    }

    public static PostCard postCard(InteriorPost post){
        String thumb = post.getThumbnailPath();
        if(thumb != null && thumb.startsWith("/images/")){
            thumb = null;
        }
        String nickname = post.getAuthor() == null ? "" : post.getAuthor().getNickname();
        return new PostCard(
                post.getId(),
                post.getTitle(),
                post.getStyle().name(),
                post.getStyle().getLabel(),
                thumb,
                post.getRoomSize(),
                post.getBudget(),
                post.getViewCount(),
                post.getLikeCount(),
                post.getCommentCount(),
                nickname
        );
    }
}