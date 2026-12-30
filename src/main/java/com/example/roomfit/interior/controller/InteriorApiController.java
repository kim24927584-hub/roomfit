package com.example.roomfit.interior.controller;

import com.example.roomfit.global.dto.ApiViews;
import com.example.roomfit.interior.dto.InteriorPostFormDto;
import com.example.roomfit.interior.service.InteriorPostService;
import com.example.roomfit.interior.entity.InteriorStyle;
import com.example.roomfit.member.entity.Member;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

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

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Long> create(
            @AuthenticationPrincipal Member member,
            @Valid @ModelAttribute InteriorPostFormDto form,
            @RequestParam(name = "image", required = false) MultipartFile image) throws Exception{
        Long id = interiorPostService.create(member.getId(), form, image);
        return Map.of("id", id);
    }


}
