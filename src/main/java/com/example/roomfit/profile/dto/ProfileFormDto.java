package com.example.roomfit.profile.dto;

import com.example.roomfit.interior.entity.InteriorStyle;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfileFormDto {

	@NotNull
	@DecimalMin(value = "0.1", message = "방 크기는 0보다 커야 합니다.")
	@Digits(integer = 3, fraction = 1)
	private BigDecimal roomSize;

	// 인테리어 예산 (원 단위)
	@NotNull
	@Min(value = 10000, message = "예산은 최소 1만원 이상이어야 합니다.")
	private Integer budget;

	@NotNull
	private InteriorStyle preferredStyle;

	@Size(max = 50, message = "생활패턴은 50자 이하여야 합니다.")
	private String lifestyle;

	private boolean hasFurniture;

	@Size(max = 20, message = "수면패턴은 20자 이하여야 합니다.")
	private String sleepPattern;
}