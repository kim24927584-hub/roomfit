package com.example.roomfit.global.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "00 공통")
@RestController
@RequiredArgsConstructor
public class HealthController {
    private final JdbcTemplate jdbc;

    // DB에서 직접 쿼리를 실행해 실제 연결 여부를 확인합니다.
    @Operation(summary = "서버 및 DB 연결 확인")
    @GetMapping("/api/health")
    public Map<String, String> health() {
        jdbc.queryForObject("SELECT 1", Integer.class);
        return Map.of("status", "UP");
    }
}
