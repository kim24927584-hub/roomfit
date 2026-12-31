package com.example.roomfit.review.controller;

import com.example.roomfit.member.entity.Member;
import com.example.roomfit.review.dto.ReviewRequest;
import com.example.roomfit.review.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "07 리뷰")
@RestController
@RequestMapping("/api/shop")
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;

    @Operation(summary = "리뷰작성")
    @PostMapping("/{id}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> review(
            @PathVariable("id") Long id,
            @Parameter(hidden = true) @AuthenticationPrincipal Member member,
            @Valid @RequestBody ReviewRequest body) {
        int rating = body.rating();
        String content = body.content() == null ? "" : body.content();
        reviewService.addReview(member.getId(), id, rating, content);
        return Map.of("message", "리뷰를 등록했습니다.");
    }
}
