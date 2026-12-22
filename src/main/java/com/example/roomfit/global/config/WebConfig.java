package com.example.roomfit.global.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${app.upload-dir}")
    private String uploadDir;


    // 정적 파일 처리 (예: /images, /css 등) (수정예정)
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        String location = Path.of(uploadDir)
                .toAbsolutePath()
                .normalize()
                .toUri()
                .toString();

        if(!location.endsWith("/")) {
            location += "/";
        }

        registry.addResourceHandler("/uploadDir/**")
                .addResourceLocations(location);
    }

}
