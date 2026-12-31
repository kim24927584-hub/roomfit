package com.example.roomfit.global.config;

import com.example.roomfit.member.entity.Member;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.security.web.csrf.CsrfTokenRequestHandler;
import org.springframework.security.web.csrf.XorCsrfTokenRequestAttributeHandler;
import org.springframework.security.web.csrf.InvalidCsrfTokenException;
import org.springframework.security.web.csrf.MissingCsrfTokenException;

import org.springframework.util.StringUtils;

import tools.jackson.databind.ObjectMapper;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // 1. Spring Security 보안 필터 설정
    @Bean
    SecurityFilterChain filterChain(
            HttpSecurity http,
            ObjectMapper objectMapper
    ){
        http
                // 2. API 접근 권한 설정
                .authorizeHttpRequests(auth -> auth
                        // Swagger 문서 및 서버 상태 확인 API
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs",
                                "/v3/api-docs/**",
                                "/api/health",
                                "/error"
                        ).permitAll()
                        // 회원 인증 관련 POST 요청
                        // 비로그인 상태에서도 로그인, 회원가입, 아이디 찾기, 비밀번호 찾기 가능
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/auth/login",
                                "/api/auth/register",
                                "/api/auth/find-id",
                                "/api/auth/find-pw"
                        ).permitAll()
                        // 현재 로그인 상태 및 회원 정보 조회
                        // 비로그인 상태에서도 접근 가능
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/auth/me"
                        ).permitAll()
                        // 공통 메타 정보 및 홈 화면 조회
                        // 비로그인 사용자도 접근 가능
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/meta",
                                "/api/home"
                        ).permitAll()
                        // 인테리어 게시글 목록 및 상세 조회
                        // 상세 조회의 id는 숫자만 허용
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/interior",
                                "/api/interior/{id:\\d+}"
                        ).permitAll()
                        // 커뮤니티 게시글 목록 및 상세 조회
                        // 비로그인 사용자도 게시글 조회 가능
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/community",
                                "/api/community/{id:\\d+}"
                        ).permitAll()
                        // 쇼핑몰 상품 목록 및 상세 조회
                        // 비로그인 사용자도 상품 조회 가능
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/shop",
                                "/api/shop/{id:\\d+}"
                        ).permitAll()
                        // 이미지 경로 요청
                        // 비로그인 사용자도 가능하도록 수정
                        .requestMatchers(
                                HttpMethod.GET,
                                "/uploads/**"
                        ).permitAll()
                        // 관리자 API 접근 권한 설정
                        .requestMatchers("/api/admin/**")
                        .hasRole("ADMIN")
                        // 위에서 허용한 API를 제외한 나머지 요청은 로그인한 회원만 접근 가능
                        .anyRequest().authenticated()
                )
                // 3. 로그인 설정
                .formLogin(form -> form
                        .loginProcessingUrl("/api/auth/login")
                        .usernameParameter("loginId")
                        .passwordParameter("password")
                        // 로그인 성공 시 실행
                        .successHandler(
                                (request, response, authentication) -> {
                                    // 인증된 사용자 객체가 Member 타입인지 확인
                                    // null이거나 Member 타입이 아닌 경우 예외 발생
                                    if (!(authentication.getPrincipal() instanceof Member member)) {
                                        throw new IllegalStateException(
                                                "인증된 회원 정보를 확인할 수 없습니다."
                                        );
                                    }
                                    // 인증된 회원 정보를 JSON 형태로 반환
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
                                        // HTTP 401 상태 코드 및
                                        // 로그인 실패 메시지 반환
                                        writeJson(
                                                response,
                                                HttpServletResponse
                                                        .SC_UNAUTHORIZED,
                                                objectMapper,
                                                Map.of("message","아이디 또는 비밀번호가 올바르지 않습니다.")
                                        )
                        )
                )

                // 4. 로그아웃 설정
                .logout(logout -> logout
                        .logoutUrl("/api/auth/logout")
                        // 로그아웃 성공 시 HTTP 204 반환
                        // 별도의 응답 데이터는 반환하지 않음
                        .logoutSuccessHandler(
                                (request, response, authentication) ->
                                        response.setStatus(HttpServletResponse.SC_NO_CONTENT))
                        // 서버에 저장된 로그인 세션 무효화
                        .invalidateHttpSession(true)
                        // SecurityContext에 저장된 인증 정보 제거
                        .clearAuthentication(true)
                        // 브라우저에 저장된 세션 쿠키 삭제
                        .deleteCookies("JSESSIONID")
                )

                // 5. 인증 및 접근 권한 오류 처리
                .exceptionHandling(ex -> ex
                        // 로그인하지 않은 사용자가 인증이 필요한 API에 접근한 경우
                        .authenticationEntryPoint(
                                (request, response, authException) ->
                                        // HTTP 401 Unauthorized 반환
                                        writeJson(
                                                response,
                                                HttpServletResponse
                                                        .SC_UNAUTHORIZED,
                                                objectMapper,
                                                Map.of("message", "로그인이 필요합니다.")
                                        )
                        )

                        // 접근 권한이 없거나 CSRF 토큰 검증에 실패한 경우
                        .accessDeniedHandler(
                                (request, response, accessDeniedException) -> {
                                    // CSRF 토큰이 없거나 올바르지 않은 경우
                                    if (accessDeniedException
                                            instanceof MissingCsrfTokenException
                                            || accessDeniedException
                                            instanceof InvalidCsrfTokenException) {
                                        writeJson(
                                                response,
                                                HttpServletResponse.SC_FORBIDDEN,
                                                objectMapper,
                                                Map.of("message","CSRF 토큰이 없거나 유효하지 않습니다.")
                                        );
                                        return;
                                    }
                                    // 일반적인 접근 권한 오류
                                    // HTTP 403 Forbidden 반환
                                    writeJson(
                                            response,
                                            HttpServletResponse.SC_FORBIDDEN,
                                            objectMapper,
                                            Map.of("message","접근에 필요한 권한이 없습니다.")
                                    );
                                }
                        )
                )

                // 6. CSRF 보안 설정
                .csrf(csrf -> csrf
                        // CSRF 토큰을 XSRF-TOKEN 쿠키에 저장
                        // React가 JavaScript로 쿠키 값을 읽을 수 있도록 설정
                        .csrfTokenRepository(
                                CookieCsrfTokenRepository
                                        .withHttpOnlyFalse()
                        )
                        // React SPA 환경에서 사용할
                        // CSRF 토큰 처리 방식 설정
                        .csrfTokenRequestHandler(
                                spaCsrfTokenRequestHandler()
                        )
                )

                // 7. HTTP 응답 보안 헤더 설정
                .headers(headers -> headers
                        // 동일한 출처에서만 iframe 사용 허용
                        // H2 Console 등의 iframe 사용을 고려한 설정
                        .frameOptions(frame -> frame.sameOrigin())
                );
        return http.build();
    }

    // 8. 비밀번호 해시 처리 객체 등록
    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCrypt 방식으로 비밀번호 해시 처리 및 검증
        return new BCryptPasswordEncoder();
    }

    // 9. 회원 응답 데이터 구성
    public static Map<String, Object> memberBody(Member member) {
        // 데이터 추가 순서를 유지하는 Map 생성
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("id", member.getId());
        body.put("loginId", member.getLoginId());
        body.put("nickname", member.getNickname());
        body.put("email", member.getEmail());
        body.put("phone", member.getPhone());
        body.put("gender", member.getGender() == null ? null: member.getGender().name());
        // 회원 권한 Enum을 문자열로 변환
        // USER 또는 ADMIN 반환
        body.put("role", member.getRole().name());
        // 비밀번호를 제외한 회원 정보 반환
        return body;
    }

    // 10. 공통 JSON 응답 처리
    private static void writeJson(
            HttpServletResponse response,
            int status,
            ObjectMapper objectMapper,
            Object body
    ) throws IOException {
        response.setStatus(status);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        objectMapper.writeValue(
                response.getWriter(),
                body
        );
    }

    // 11. React SPA용 CSRF 토큰 처리
    /*
     * React가 XSRF-TOKEN 쿠키 값을 읽어
     * X-XSRF-TOKEN 요청 헤더로 전달할 수 있도록 설정한다.
     */
    private static CsrfTokenRequestHandler
    spaCsrfTokenRequestHandler() {
        // 마스킹되지 않은 원본 CSRF 토큰 처리 객체
        CsrfTokenRequestAttributeHandler plain =
                new CsrfTokenRequestAttributeHandler();
        // 마스킹된 CSRF 토큰 처리 객체
        // BREACH 공격 방어를 위한 토큰 처리
        XorCsrfTokenRequestAttributeHandler xor =
                new XorCsrfTokenRequestAttributeHandler();
        // CSRF 토큰 처리 인터페이스를 익명 클래스로 구현
        return new CsrfTokenRequestHandler() {
            // CSRF 토큰 준비 및 요청 속성 처리
            @Override
            public void handle(
                    HttpServletRequest request,
                    HttpServletResponse response,
                    Supplier<CsrfToken> csrfToken
            ) {
                // 마스킹된 CSRF 토큰 처리
                xor.handle(request, response, csrfToken);
                // 지연된 CSRF 토큰을 불러와
                // 필요한 경우 토큰 생성 및 쿠키 저장 유도
                csrfToken.get();
            }
            // 클라이언트가 전달한 CSRF 토큰 값 확인
            @Override
            public String resolveCsrfTokenValue(
                    HttpServletRequest request,
                    CsrfToken csrfToken
            ) {
                // X-XSRF-TOKEN 요청 헤더 값 가져오기
                String header =
                        request.getHeader(csrfToken.getHeaderName());
                // 요청 헤더에 유효한 문자열이 존재하는지 확인
                if (StringUtils.hasText(header)) {
                    // React 및 Swagger에서 전달한
                    // 마스킹되지 않은 원본 토큰 처리
                    return plain.resolveCsrfTokenValue(
                            request,
                            csrfToken
                    );
                }
                // 요청 헤더에 값이 없으면
                // 마스킹된 토큰 처리 방식 사용
                return xor.resolveCsrfTokenValue(
                        request,
                        csrfToken
                );
            }
        };
    }
}