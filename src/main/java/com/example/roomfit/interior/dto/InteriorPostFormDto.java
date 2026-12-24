package com.example.roomfit.interior.dto;

import com.example.roomfit.interior.entity.InteriorStyle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class InteriorPostFormDto {

    // 인테리어 스타일
    @NotNull
    private InteriorStyle style;

    // 게시글 제목
    @NotBlank
    @Size(max = 200)
    private String title;

    // 게시글 내용
    @NotBlank
    private String content;

    // 방 크기
    private BigDecimal roomSize;

    // 인테리어 예산
    private Integer budget;

    // 가구 태그 존재 여부
    private boolean hasFurnitureTag;
}