package com.example.roomfit.global.config;

import com.example.roomfit.member.entity.Member;
import jakarta.servlet.http.HttpServletResponse;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.security.web.csrf.CsrfTokenRequestHandler;
import org.springframework.security.web.csrf.XorCsrfTokenRequestAttributeHandler;

import tools.jackson.databind.ObjectMapper;

// 공통 보안 환경 설정
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(
            HttpSecurity http,
            ObjectMapper objectMapper
    ) throws Exception {

        // 1. API 접근 권한 설정
        http.authorizeHttpRequests(auth -> auth

                        // Swagger UI 및 OpenAPI 문서 접근 허용
                        // 서버 상태 확인 및 오류 페이지 접근 허용
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs",
                                "/v3/api-docs/**",
                                "/api/health",
                                "/error"
                        ).permitAll()

                        // 로그인 없이 접근 가능한 회원 인증 관련 API
                        .requestMatchers(
                                "/api/auth/login",
                                "/api/auth/register",
                                "/api/auth/find-id",
                                "/api/auth/find-pw",
                                "/api/auth/me"
                        ).permitAll()

                        // 관리자 권한을 가진 회원만 접근 가능한 API
                        .requestMatchers("/api/admin/**")
                        .hasRole("ADMIN")

                        // 대부분 비로그인도 가능하게 설정
                        .requestMatchers("/api/health").permitAll()
                        // 나머지 요청은 로그인 필요
                        .anyRequest().authenticated()
                )

                // 2. 로그인 설정
                .formLogin(form -> form

                        // Spring Security가 처리할 로그인 요청 주소
                        .loginProcessingUrl("/api/auth/login")

                        // 기본 username 대신 loginId 사용
                        .usernameParameter("loginId")

                        // 로그인 성공 시 실행
                        .successHandler(
                                (request, response, authentication) -> {

                                    // 인증에 성공한 회원 정보 가져오기
                                    Member member =
                                            (Member) authentication
                                                    .getPrincipal();

                                    // HTTP 200 및 회원 정보 JSON 반환
                                    writeJson(
                                            response,
                                            HttpServletResponse.SC_OK,
                                            objectMapper,
                                            memberBody(member)
                                    );
                                }
                        )

                        // 로그인 실패 시 실행
                        .failureHandler(
                                (request, response, exception) ->

                                        // HTTP 401 및 오류 메시지 반환
                                        writeJson(
                                                response,
                                                HttpServletResponse
                                                        .SC_UNAUTHORIZED,
                                                objectMapper,
                                                Map.of(
                                                        "message",
                                                        "아이디 또는 비밀번호가 올바르지 않습니다."
                                                )
                                        )
                        )
                )

                // 3. 로그아웃 설정
                .logout(logout -> logout

                        // Spring Security가 처리할 로그아웃 요청 주소
                        .logoutUrl("/api/auth/logout")

                        // 로그아웃 성공 시 HTTP 204 반환
                        .logoutSuccessHandler(
                                (request, response, authentication) ->
                                        response.setStatus(
                                                HttpServletResponse
                                                        .SC_NO_CONTENT
                                        )
                        )

                        // 서버에 저장된 로그인 세션 무효화
                        .invalidateHttpSession(true)

                        // 브라우저에 저장된 세션 쿠키 삭제
                        .deleteCookies("JSESSIONID")
                )

                // 4. 인증 및 권한 오류 처리
                .exceptionHandling(ex -> ex

                        // 로그인하지 않은 사용자가 보호된 API에 접근한 경우
                        // HTTP 401 및 로그인 필요 메시지 반환
                        .authenticationEntryPoint(
                                (request, response, authException) ->
                                        writeJson(
                                                response,
                                                HttpServletResponse
                                                        .SC_UNAUTHORIZED,
                                                objectMapper,
                                                Map.of(
                                                        "message",
                                                        "로그인이 필요합니다."
                                                )
                                        )
                        )

                        // 접근 권한이 없거나 CSRF 검증에 실패한 경우
                        // HTTP 403 및 권한 오류 메시지 반환
                        .accessDeniedHandler(
                                (request, response, accessDeniedException) ->
                                        writeJson(
                                                response,
                                                HttpServletResponse
                                                        .SC_FORBIDDEN,
                                                objectMapper,
                                                Map.of(
                                                        "message",
                                                        "권한이 없습니다."
                                                )
                                        )
                        )
                )

                // 5. CSRF 보안 설정
                .csrf(csrf -> csrf

                        // CSRF 토큰을 XSRF-TOKEN 쿠키에 저장
                        // React 및 Swagger에서 쿠키 값을 읽을 수 있도록 설정
                        .csrfTokenRepository(
                                CookieCsrfTokenRepository
                                        .withHttpOnlyFalse()
                        )

                        // React SPA 환경에 맞는 CSRF 토큰 처리
                        .csrfTokenRequestHandler(
                                spaCsrfTokenRequestHandler()
                        )
                )

                // 6. HTTP 응답 보안 헤더 설정
                .headers(headers ->

                        // 동일한 출처에서만 iframe 사용 허용
                        headers.frameOptions(
                                frame -> frame.sameOrigin()
                        )
                );

        // 지금까지 설정한 보안 정책을 기반으로 보안 필터 생성
        return http.build();
    }

    // 7. 비밀번호 해시 처리 객체 등록
    @Bean
    public PasswordEncoder passwordEncoder() {

        // BCrypt 방식으로 비밀번호 해시 처리 및 검증
        return new BCryptPasswordEncoder();
    }

    // 8. 회원 응답 데이터 구성
    public static Map<String, Object> memberBody(Member member) {

        // 데이터 추가 순서를 유지하는 Map 생성
        Map<String, Object> body = new LinkedHashMap<>();

        // 회원 기본 정보 저장
        body.put("id", member.getId());
        body.put("loginId", member.getLoginId());
        body.put("name", member.getName());
        body.put("nickname", member.getNickname());
        body.put("email", member.getEmail());
        body.put("phone", member.getPhone());

        // 성별 값이 존재하면 Enum 이름을 문자열로 반환
        // 성별 값이 존재하지 않으면 null 반환
        body.put(
                "gender",
                member.getGender() == null
                        ? null
                        : member.getGender().name()
        );

        // 회원 권한 Enum을 문자열로 변환하여 저장
        body.put("role", member.getRole().name());

        // 비밀번호를 제외한 회원 정보 반환
        return body;
    }

    // 9. 공통 JSON 응답 처리
    private static void writeJson(
            HttpServletResponse response,
            int status,
            ObjectMapper objectMapper,
            Object body
    ) throws java.io.IOException {

        // HTTP 상태 코드 설정
        response.setStatus(status);

        // 응답 데이터 형식을 JSON으로 설정
        response.setContentType(
                MediaType.APPLICATION_JSON_VALUE
        );

        // 한글 깨짐 방지를 위한 문자 인코딩 설정
        response.setCharacterEncoding("UTF-8");

        // Java 객체를 JSON으로 변환하여 HTTP 응답에 작성
        objectMapper.writeValue(
                response.getWriter(),
                body
        );
    }

    // 10. React SPA용 CSRF 토큰 처리
    /**
     * React가 XSRF-TOKEN 쿠키 값을 읽어
     * X-XSRF-TOKEN 요청 헤더로 전달할 수 있도록 설정한다.
     */
    private static CsrfTokenRequestHandler
    spaCsrfTokenRequestHandler() {

        // 마스킹되지 않은 원본 CSRF 토큰 처리 객체
        CsrfTokenRequestAttributeHandler plain =
                new CsrfTokenRequestAttributeHandler();

        // 마스킹된 CSRF 토큰 처리 객체
        XorCsrfTokenRequestAttributeHandler xor =
                new XorCsrfTokenRequestAttributeHandler();

        // CSRF 토큰 처리 인터페이스를 익명 클래스로 구현
        return new CsrfTokenRequestHandler() {

            // CSRF 토큰 준비 및 요청 속성 처리
            @Override
            public void handle(
                    jakarta.servlet.http.HttpServletRequest request,
                    jakarta.servlet.http.HttpServletResponse response,
                    java.util.function.Supplier<
                            org.springframework.security.web.csrf.CsrfToken
                            > csrfToken
            ) {

                // 마스킹된 CSRF 토큰 처리
                xor.handle(request, response, csrfToken);

                // 지연된 CSRF 토큰을 불러와 쿠키 생성 및 저장 유도
                csrfToken.get();
            }

            // 클라이언트가 전달한 CSRF 토큰 값 확인
            @Override
            public String resolveCsrfTokenValue(
                    jakarta.servlet.http.HttpServletRequest request,
                    org.springframework.security.web.csrf.CsrfToken csrfToken
            ) {

                // X-XSRF-TOKEN 요청 헤더 값 가져오기
                String header =
                        request.getHeader(
                                csrfToken.getHeaderName()
                        );

                // 요청 헤더에 유효한 문자열이 존재하는지 확인
                if (org.springframework.util.StringUtils
                        .hasText(header)) {

                    // React 및 Swagger가 전달한 원본 CSRF 토큰 처리
                    return plain.resolveCsrfTokenValue(
                            request,
                            csrfToken
                    );
                }

                // 요청 헤더 값이 없으면 마스킹된 토큰 처리
                return xor.resolveCsrfTokenValue(
                        request,
                        csrfToken
                );
            }
        };
    }
}