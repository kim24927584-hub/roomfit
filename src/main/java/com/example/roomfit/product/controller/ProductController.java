package com.example.roomfit.product.controller;

import com.example.roomfit.global.dto.ApiViews;
import com.example.roomfit.product.service.ShopService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// 요청을 검증하고 서비스에 위임하는 API
@Tag(name = "04 상품")
@RestController
@RequestMapping("/api/shop")
@RequiredArgsConstructor
public class ProductController {
    private final ShopService shopService;

    @Operation(summary = "판매 상품 목록")
    @GetMapping
    public List<ApiViews.ProductBody> list() {
        return shopService.listAll().stream().map(ApiViews::product).toList();
    }
}
