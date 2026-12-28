package com.example.roomfit.interior.Service;

import com.example.roomfit.global.enums.PostStatus;
import com.example.roomfit.interior.entity.InteriorPost;
import com.example.roomfit.interior.entity.InteriorStyle;
import com.example.roomfit.interior.repository.InteriorPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
public class InteriorPostService {

    private final InteriorPostRepository interiorPostRepository;


    public Page<InteriorPost> list(InteriorStyle style, Pageable pageable) {
        if (style == null) {
            return interiorPostRepository.findByStatus(PostStatus.VISIBLE, pageable);
        }
        return interiorPostRepository.findByStatusAndStyle(PostStatus.VISIBLE, style, pageable);
    }

    @Transactional(readOnly = true)
    public Page<InteriorPost> listForView(InteriorStyle style, Pageable pageable) {
        Page<InteriorPost> page = list(style, pageable);
        // getContent() : 현재 페이지의 게시글 목록을 가져옴
        // forEach() : 게시글을 하나씩 꺼내서 반복 실행
        // InteriorPost::getThumbnailPath : 각 게시글의 대표 이미지 경로 조회
        // 이미지 데이터에 미리 접근하기 위한 작업
        page.getContent().forEach(InteriorPost::getThumbnailPath);
        return page;
        // list + getThumbnailPath
    }

    @Transactional(readOnly = true)
    public List<InteriorPost> listRecentForView(int limit) {
    // find-조회 Top50-최대50개 ByStatus-게시글 상태 조건(PostStatus.VISIBLE) OrderBy-정렬 CreateAt-작성일 Desc-내림차순(최신순)
        List<InteriorPost> posts = interiorPostRepository.findTop50ByStatusOrderByCreatedAtDesc(PostStatus.VISIBLE);
        posts.forEach(InteriorPost::getThumbnailPath);
        return posts.stream().limit(limit).toList();
    }

    @Transactional(readOnly = true)
    public List<InteriorPost> listPopularForView(int limit) {
        List<InteriorPost> posts = interiorPostRepository.findTop20ByStatusOrderByLikeCountDescViewCountDescCreatedAtDesc(PostStatus.VISIBLE);
        posts.forEach(InteriorPost::getThumbnailPath);
        return posts.stream().limit(limit).toList();
    }

}
