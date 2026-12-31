package com.example.roomfit.interior.service;

import com.example.roomfit.comment.entity.Comment;
import com.example.roomfit.comment.repository.CommentRepository;
import com.example.roomfit.file.service.FileStorageService;
import com.example.roomfit.global.enums.PostStatus;
import com.example.roomfit.global.enums.PostType;
import com.example.roomfit.global.exception.BusinessException;
import com.example.roomfit.global.exception.ResourceNotFoundException;
import com.example.roomfit.interior.dto.InteriorPostFormDto;
import com.example.roomfit.interior.entity.InteriorPost;
import com.example.roomfit.interior.entity.InteriorStyle;
import com.example.roomfit.interior.entity.PostImage;
import com.example.roomfit.interior.repository.InteriorPostRepository;
import com.example.roomfit.like.repository.PostLikeRepository;
import com.example.roomfit.member.entity.Member;
import com.example.roomfit.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class InteriorPostService {

    private final InteriorPostRepository interiorPostRepository;
    private final MemberService memberService;
    private final FileStorageService fileStorageService;
    private final CommentRepository commentRepository;
    private final PostLikeRepository postLikeRepository;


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

    // 인테리어 게시글 작성
    @Transactional
    public Long create(Long memberId, InteriorPostFormDto dto, MultipartFile image) throws IOException {
        Member author = memberService.findById(memberId);
        InteriorPost post = InteriorPost.builder()
                .author(author)
                .style(dto.getStyle())
                .title(dto.getTitle())
                .content(dto.getContent())
                .roomSize(dto.getRoomSize())
                .budget(dto.getBudget())
                .hasFurnitureTag(dto.isHasFurnitureTag())
                .build();
        String path = fileStorageService.storeInteriorImage(image);
        if(path != null) {
            post.addImage(PostImage.builder()
                    .filePath(path)
                    .thumbnail(true)
                    .sortOrder(0)
                    .build());
        }
        return interiorPostRepository.save(post).getId();
    }

    // 게시글 상세 조회에 필요한 데이터를 하나로 묶어서 반환
    public record InteriorPostDetailView(
            InteriorPost post,
            List<Comment> comments,
            boolean liked
    ) {
    }

    // 현재 로그인한 회원이 해당 게시글에 좋아요를 눌렀는지 확인
    public boolean isLiked(Long postId, Long memberId) {
        return memberId != null && postLikeRepository.existsByMemberIdAndPostId(memberId, postId);
    }

    // 게시글 상세조회
    @Transactional
    public InteriorPostDetailView loadDetailPage(Long id, Long memberId) {
        InteriorPost post = interiorPostRepository.findByIdAndStatus(id, PostStatus.VISIBLE)
                .orElseThrow(() -> new ResourceNotFoundException("게시글을 읽을 수 없습니다"));
        post.increaseViewCount(); // 조회수
        post.getAuthor().getNickname(); //  작성자 닉네임조회
        post.getThumbnailPath(); // 이미지 썸네일 경로 조회
        List<Comment> comments = // 인테리어 댓글목록 (Author, parent)
                commentRepository.findByPostTypeAndPostIdAndStatusOrderByCreatedAtAsc(
                        PostType.INTERIOR, id, PostStatus.VISIBLE);
        boolean liked = isLiked(id, memberId);//로그인시 좋아요 여부(member null이면 false)
        return new InteriorPostDetailView(post, comments, liked);
    }

    // 본인 게시글인지 확인
    private InteriorPost getOwnedPost(Long postId, Long memberId) {
        InteriorPost post = interiorPostRepository.findById(postId) // 게시글 번호로 게시글 조회
                .orElseThrow(() -> new ResourceNotFoundException("게시글을 찾을 수 없습니다."));
        if(!post.getAuthor().getId().equals(memberId)) { // 게시글 작성자와 로그인한 회원의 Id비교 memberId-현재 로그인한 회원 번호
            throw new BusinessException("수정 권한이 없습니다.");
        }
        return post;
    }

    //게시글 수정
    public void update(Long postId, Long memberId, InteriorPostFormDto dto, MultipartFile image) throws  IOException{
        InteriorPost post = getOwnedPost(postId, memberId); // getOwnedPost메서드를 통해 본인 게시글인지 검증
            post.setStyle(dto.getStyle());
            post.setTitle(dto.getTitle());
            post.setContent(dto.getContent());
            post.setRoomSize(dto.getRoomSize());
            post.setBudget((dto.getBudget()));
            post.setHasFurnitureTag(dto.isHasFurnitureTag());
            post.setUpdatedAt(LocalDateTime.now()); // 수정한 시간
            if (image != null && !image.isEmpty()) { // 새로운 이미지가 있는 경우
                String path = fileStorageService.storeInteriorImage(image);
                post.getImages().clear(); // 기존 이미지 삭제
                post.addImage(PostImage.builder().filePath(path).thumbnail(true).build());
            }

    }

    // 게시글 삭제
    @Transactional
    public void delete(Long postId, Long memberId) {
        InteriorPost post = getOwnedPost(postId, memberId);
        post.setStatus(PostStatus.DELETED);
    }


}
