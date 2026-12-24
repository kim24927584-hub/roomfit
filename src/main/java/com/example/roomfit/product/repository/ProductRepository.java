package com.example.roomfit.product.repository;

import com.example.roomfit.interior.entity.InteriorStyle;
import com.example.roomfit.product.entity.Product;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

// 데이터 조회 및 저장 규칙
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByOnSaleTrueAndStyleTagAndPriceLessThanEqualOrderByAvgRatingDesc(
            InteriorStyle styleTag, int maxPrice);

    List<Product> findByOnSaleTrueOrderByAvgRatingDesc();

    Optional<Product> findByIdAndOnSaleTrue(Long id);

    Optional<Product> findByName(String name);
}
