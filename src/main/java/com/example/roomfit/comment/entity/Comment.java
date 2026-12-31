package com.example.roomfit.comment.entity;

import com.example.roomfit.global.enums.PostStatus;
import com.example.roomfit.global.enums.PostType;
import com.example.roomfit.member.entity.Member;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Comment {

    // 댓글 고유 번호
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 게시글 종류 (인테리어, 커뮤니티)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PostType postType;

    // 댓글이 작성된 게시글의 고유 번호
    @Column(nullable = false)
    private Long postId;

    // 댓글 작성자
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Member author; // author_id FK

    // 대댓글
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Comment parent;

    // 댓글 내용 (최대 1000자)
    @Column(nullable = false, length = 1000)
    private String content;

    // 댓글 작성 시간
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    // 댓글 상태 (기본값: 공개)
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private PostStatus status = PostStatus.VISIBLE;
}