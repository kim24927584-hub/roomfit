package com.example.roomfit.global.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.*;
import io.swagger.v3.oas.models.parameters.RequestBody;
import io.swagger.v3.oas.models.responses.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Swagger API 문서 공통 환경 설정
@Configuration
public class SwaggerConfig {

    // OpenAPI 설정 객체를 Spring Bean으로 등록
    @Bean
    public OpenAPI roomfitApi() {

        // 1. 로그인 요청 데이터 구조 설정
        // 로그인과 로그아웃은 Controller가 아닌
        // Spring Security 필터에서 처리하므로 문서에 직접 등록
        ObjectSchema form = new ObjectSchema();

        // 로그인 아이디를 문자열 타입으로 설정
        form.addProperty("loginId", new StringSchema());

        // 비밀번호를 문자열 및 password 형식으로 설정
        form.addProperty(
                "password",
                new StringSchema().format("password")
        );

        // 로그인 아이디와 비밀번호를 필수 입력값으로 설정
        form.addRequiredItem("loginId");
        form.addRequiredItem("password");

        // 2. 로그인 API 문서 설정
        Operation login = new Operation()

                // 로그인 API의 고유 식별자 설정
                .operationId("sessionLogin")

                // Swagger에서 인증 관련 API 그룹으로 분류
                .addTagsItem("01 인증")

                // API 제목 및 상세 설명 설정
                .summary("세션 로그인")
                .description(
                        "로그인 직후 GET /api/auth/me를 실행해 CSRF 쿠키를 갱신하세요."
                )

                // 로그인 요청 데이터 형식 설정
                .requestBody(
                        new RequestBody()

                                // 요청 데이터 필수 입력 설정
                                .required(true)

                                // Spring Security 로그인 요청 방식에 맞게
                                // application/x-www-form-urlencoded 형식 사용
                                .content(
                                        new Content()
                                                .addMediaType(
                                                        "application/x-www-form-urlencoded",
                                                        new MediaType().schema(form)
                                                )
                                )
                )

                // 로그인 결과에 따른 HTTP 응답 문서 설정
                .responses(
                        new ApiResponses()

                                // 로그인 성공 시 HTTP 200
                                .addApiResponse(
                                        "200",
                                        new ApiResponse()
                                                .description("로그인 성공")
                                )

                                // 로그인 실패 시 HTTP 401
                                .addApiResponse(
                                        "401",
                                        new ApiResponse()
                                                .description("로그인 실패")
                                )
                );

        // 3. 로그아웃 API 문서 설정
        Operation logout = new Operation()

                // 로그아웃 API의 고유 식별자 설정
                .operationId("sessionLogout")

                // 로그인 API와 동일한 인증 그룹으로 분류
                .addTagsItem("01 인증")

                // 로그아웃 API 제목 설정
                .summary("로그아웃")

                // 로그아웃 성공 시 HTTP 204 응답 문서 설정
                .responses(
                        new ApiResponses()
                                .addApiResponse(
                                        "204",
                                        new ApiResponse()
                                                .description("세션 종료")
                                )
                );

        // 4. Roomfit OpenAPI 기본 정보 설정
        return new OpenAPI()
                .info(
                        new Info()

                                // Swagger 문서 제목 설정
                                .title("RoomFit | 회원과 쇼핑")

                                // API 문서 버전 설정
                                .version("1.0")

                                // API 사용 순서 및 관리자 권한 설명
                                .description(
                                        "회원가입 → 로그인 → 현재 회원 조회 → 보호된 API 실행. 관리자 상품 관리는 ADMIN 전용입니다."
                                )
                )

                // 5. Spring Security 로그인 API를 POST 방식으로 등록
                .path(
                        "/api/auth/login",
                        new PathItem().post(login)
                )

                // 6. Spring Security 로그아웃 API를 POST 방식으로 등록
                .path(
                        "/api/auth/logout",
                        new PathItem().post(logout)
                );
    }
}