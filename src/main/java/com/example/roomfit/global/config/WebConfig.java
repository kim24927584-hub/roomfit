package com.example.roomfit.global.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;

@Configuration
public class WebConfig implements WebMvcConfigurer {


    @Value("${app.upload-dir}") // application.yml에 있는 app:upload-dir의 경로를 참조(${user.home}/roomfit-uploads/)
    private String uploadDir; // ${user.home}/roomfit-uploads/ 이 경로를 uploadDir에 문자열로 할당


    // 정적 파일 처리 (예: /images, /css 등)
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // registry는 어떤 URL로 요청이 들어왔을 때 어느 폴더에서 파일을 찾을지 등록하는 역할

        // 문자열 업로드 폴더 경로를 절대 경로의 file URI 문자열로 변환

        String location = Path.of(uploadDir) // Path.of <- 문자열로된 경로를 진짜 경로로 인식
                .toAbsolutePath() // 상대경로를 절대경로(파일의 전체 위치)로 변환하는 메서드 ${user.home}자체가 절대경로
                .normalize()
                .toUri() // 파일 시스템 경로를 Uri형태로 변환 C:\Users\tjoeun\roomfit-uploads -> file:///C:/Users/tjoeun/roomfit-uploads/
                .toString(); // URI 객체를 문자열로 변환하는 메서드 앞에서 toUri()를 실행했기 때문에 자료형이 Uri인상태를 문자열로 변환 String location
                             // addResourceLocations()에 문자열로 전달하기 위해
        // 파일경로 마지막에 /가 없으면 추가
        if(!location.endsWith("/")) {
            location += "/";
        }

        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(location);
    }

}
