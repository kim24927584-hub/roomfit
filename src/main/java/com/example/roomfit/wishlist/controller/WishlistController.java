package com.example.roomfit.wishlist.controller;

import com.example.roomfit.member.entity.Member;
import com.example.roomfit.wishlist.service.WishlistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// 요청을 검증하고 서비스에 위임하는 API
@Tag(name = "06 찜")
@RestController
@RequestMapping("/api/shop")
@RequiredArgsConstructor
public class WishlistController {
    private final WishlistService wishlistService;

    @Operation(summary = "찜등록·해제")
    @PostMapping("/{id}/wish")
    public Map<String, String> wish(@PathVariable("id") Long id, @Parameter(hidden = true) @AuthenticationPrincipal Member member) {
        wishlistService.toggleWishlist(member.getId(), id);
        return Map.of("message", "찜이 등록·해제 되었습니다,.");
    }

}
