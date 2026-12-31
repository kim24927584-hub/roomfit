package com.example.roomfit.global.controller;


import com.example.roomfit.community.entity.CommunityBoardType;
import com.example.roomfit.global.dto.ApiViews;
import com.example.roomfit.interior.entity.InteriorStyle;
import com.example.roomfit.interior.service.InteriorPostService;
import com.example.roomfit.member.entity.Gender;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class MetaApiController {

    private final InteriorPostService interiorPostService;

    public MetaApiController(InteriorPostService interiorPostService) {
        this.interiorPostService = interiorPostService;
    }

    @GetMapping("/meta")
    public Map<String, List<ApiViews.Named>> meta() {
        return Map.of(
                "styles", Arrays.stream(InteriorStyle.values())
                        .map(style -> new ApiViews.Named(style.name(), style.getLabel()))
                        .toList(),
                "boards", Arrays.stream(CommunityBoardType.values())
                        .map(board -> new ApiViews.Named(board.name(), board.getLabel()))
                        .toList(),
                "genders", Arrays.stream(Gender.values())
                        .map(gender -> new ApiViews.Named(gender.name(), gender.name()))
                        .toList());
    }

    @GetMapping("/home")
    @Transactional(readOnly = true)
    public Map<String, Object> home() {
        return Map.of(
                "popular", interiorPostService.listPopularForView(6).stream().map(ApiViews::postCard).toList(),
                "latest", interiorPostService.listRecentForView(6).stream().map(ApiViews::postCard).toList());
    }
}
