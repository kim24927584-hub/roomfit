package com.example.roomfit.comment.repository;

import com.example.roomfit.comment.entity.Comment;
import com.example.roomfit.global.enums.PostStatus;
import com.example.roomfit.global.enums.PostType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {


    // 특정 게시글의 댓글 목록 조회
    // 댓글 작성자와 대댓글도 함께 조회
    // 작성 시간 기준 오름차순 정렬
    @EntityGraph(attributePaths = {"author,", "parent"})
    List<Comment> findByPostTypeAndPostIdAndStatusOrderByCreatedAtAsc(
            PostType postType, Long postId, PostStatus postStatus);
    //조건에 해당하는 댓글의 개수를 반환하는 메서드
    long countByPostTypeAndPostIdAndStatus(PostType postType, Long postId, PostStatus postStatus);

}
