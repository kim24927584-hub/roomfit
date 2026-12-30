package com.example.roomfit.interior.controller;

import com.example.roomfit.global.dto.ApiViews;
import com.example.roomfit.interior.Service.InteriorPostService;
import com.example.roomfit.interior.entity.InteriorStyle;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.PageRequest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@Tag(name = "인테리어")
@RestController
@RequestMapping("/api/interior")

public class InteriorApiController {
    private final InteriorPostService interiorPostService;

    public InteriorApiController(InteriorPostService interiorPostService){
        this.interiorPostService = interiorPostService;
    }

    @GetMapping
    @Transactional(readOnly = true)
    public ApiViews.PageBody<ApiViews.PostCard> list(
            // RequestParam의 기본값은 required = true지만 사용자가 전체 카테고리를 선택할 수 있으니 false로 해둔다
            @RequestParam(name = "style", required = false) InteriorStyle style,
            @RequestParam(name = "page", defaultValue = "0") int page) {
        return ApiViews.PageBody.of(
                interiorPostService.listForView(style, PageRequest.of(page, 12)).map(ApiViews::postCard)
        );
    }

}
