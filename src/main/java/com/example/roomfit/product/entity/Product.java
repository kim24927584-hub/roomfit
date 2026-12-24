package com.example.roomfit.product.entity;

import com.example.roomfit.interior.entity.InteriorStyle;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

import jakarta.validation.constraints.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// 테이블과 매핑되는 도메인 정보
@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 200)
    @Column(nullable = false, length = 200)
    private String name;


    @PositiveOrZero(message = "상품 가격은 0원 이상이어야 합니다.")
    @Column(nullable = false)
    private int price;

    @PositiveOrZero
    @Builder.Default
    private int stock = 0; // 재고 기본값 : 0

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private InteriorStyle styleTag;

    @DecimalMin("0.1")
    @Digits(integer = 3, fraction = 0)
    @Column(precision = 4, scale = 1)
    private BigDecimal roomSizeMin;

    @DecimalMin("0.1")
    @Digits(integer = 3, fraction = 0)
    @Column(precision = 4, scale = 1)
    private BigDecimal roomSizeMax;

    @Size(max = 255)
    @Column(length = 255)
    private String imagePath; //이미지경로

    @DecimalMin("0.0")
    @DecimalMax("5.0")
    @Builder.Default
    private double avgRating = 0.0; //평균평점

    @PositiveOrZero
    @Builder.Default
    private int reviewCount = 0; //리뷰수

    @Builder.Default
    private boolean onSale = true; // 판매 여부

    public String getDisplayImagePath() {
        if (imagePath != null && !imagePath.isBlank()) {
            return imagePath;
        }
        return "https://via.placeholder.com/400x300?text=No+Image"; //이미지가 없을시 대신 보여주는 더미 이미지
    }
}
