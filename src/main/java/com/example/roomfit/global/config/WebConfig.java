package com.example.roomfit.global.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${app.upload-dir}")
    private String uploadDir;


    // 정적 파일 처리 (예: /images, /css 등) (수정예정)
    public void addResourceHandlrs(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("") // 정적 파일 경로 (수정예정)
                .addResourceLocations(""); // 실제 파일 위치 (수정예정)
    }

}
