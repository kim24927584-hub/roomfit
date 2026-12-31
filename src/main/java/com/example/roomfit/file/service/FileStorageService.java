package com.example.roomfit.file.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileStorageService {

    // 이미지가 저장될 최상위 경로
    private final Path root;

    //application.yml 저장된 경로를 가져와서 문자열로 바꾼뒤 다시 경로로 쓸 수 있게 Path객체로 변환
    public FileStorageService(@Value("${app.upload-dir}") String uploadDir) throws IOException {
        this.root = Paths.get(uploadDir);
        // createDirectories-상위폴더까지 생성 resolve-기존경로에 결합 ex) C:/roomfit-uploads/interior, C:/roomfit-uploads/product
        Files.createDirectories(root.resolve("interior")); // 인테리어 이미지 저장폴더 생성
        Files.createDirectories(root.resolve("product")); // 상품 이미지 저장폴더 생성
    }

    public String storeInteriorImage(MultipartFile file) throws IOException{
        if (file == null || file.isEmpty()) { // 파일이 없으면
            return null;
        }
        String ext = getExtension(file.getOriginalFilename()); // 파일 확장자 추출 png나 jpg같은
        String fileName = UUID.randomUUID() + ext; // 무작위로 파일명을 만들고 뒤에 확장자 결합
        Path target = root.resolve("interior").resolve(fileName); // 실제 저장경로 설정
//        Files.copy(file.getInputStream(), target);
        // 위의 문장을 try-with-resources 문법으로 작성
        try(InputStream input = file.getInputStream()) { // InputStream 파일의 실제 데이터를 읽기위해 사용 파일 이름이 같더라도 안에 내용이 다르면  다름
            Files.copy(input, target); // InputStream으로 읽은 데이터를 복사 한 후에 target에 저장
        }
        return "/uploads/interior/" + fileName; // 실제 컴퓨터 저장 위치가 아닌 db에 저장될 경로/  브라우저로 접근시 http://localhost:8091/uploads/interior/abc123.png
    }

    // 상품 이미지 저장 메서드
    public String storeProductImage(MultipartFile file) throws IOException{
        if(file == null || file.isEmpty()) {
            return null;
        }
        String ext = getExtension(file.getOriginalFilename());
        String fileName = UUID.randomUUID() + ext;
        Path target = root.resolve("product").resolve(fileName);
        try(InputStream input = file.getInputStream()) {
            Files.copy(input, target);
        }
        return "/uploads/product/" + fileName;

    }

    // 확장자 추출 메서드
    private String getExtension(String name) {
        if(name == null || !name.contains(".")) {
            return".jpg"; // 기본 확장자를 jpg로 반환
        }
        return name.substring(name.lastIndexOf('.'));
    }
}

