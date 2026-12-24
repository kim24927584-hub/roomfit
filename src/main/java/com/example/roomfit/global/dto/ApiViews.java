package com.example.roomfit.global.dto;

import com.example.roomfit.product.entity.Product;
import com.example.roomfit.profile.entity.UserProfile;
import java.math.BigDecimal;
public final class ApiViews {

    private ApiViews() {
    }

    // 상품 정보 -> 프론트엔드 전달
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

    // 프로필 정보 전달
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
        // 상품 entity에서 필요한 정보 추출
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
    public static ProfileBody profile(UserProfile profile) {
        if (profile == null) {
            return null;
        }

        // 프로필 entity에서 필요한 정보 추출
        return new ProfileBody(
                profile.getRoomSize(),
                profile.getBudget(),
                profile.getPreferredStyle().name(),
                profile.getPreferredStyle().getLabel(),
                profile.getLifestyle(),
                profile.isHasFurniture(),
                profile.getSleepPattern());
    }
}