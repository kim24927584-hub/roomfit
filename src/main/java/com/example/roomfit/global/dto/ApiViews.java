package com.example.roomfit.global.dto;

import com.example.roomfit.cart.entity.Cart;
import com.example.roomfit.cart.entity.CartItem;
import com.example.roomfit.interior.entity.InteriorPost;
import com.example.roomfit.product.entity.Product;
import com.example.roomfit.profile.entity.UserProfile;
import org.springframework.data.domain.Page;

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

    public record CartLine(Long productId, String name, int price, String imagePath, int quantity) {
    }

    public record CartBody(List<CartLine> items, int totalPrice) {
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

    public static CartBody cart(Cart cart) {
        List<CartLine> lines = cart.getItems().stream().map(ApiViews::line).toList();
        int total = lines.stream().mapToInt(line -> line.price() * line.quantity()).sum();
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