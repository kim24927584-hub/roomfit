package com.example.roomfit.like.repository;

import com.example.roomfit.like.entity.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PostLikeRepository extends JpaRepository<PostLike, Long> {

    // 해당 회원이 게시글에 좋아요를 눌렀는지 확인
    boolean existsByMemberIdAndPostId(Long memberId, Long postId);
    // existByMemberIdAndPostId - 상세 페이지에 접속했을 때 하트 버튼의 상태를 표시하는 데 사용

    // 회원 + 게시글 좋아요 데이터 가져오기 - 좋아요 취소시 삭제 할려고
    //종아요 행 1건 조회 (Optional.empty() ) - 있으면 취소(Delete) , 없으면 insert
    Optional<PostLike> findByMemberIdAndPostId(Long memberId, Long postId);

    //특정 게시글 좋아요 수
    long countByPostId(Long postId);

    //비슷한 사용자들이 종아한 게시글 id 조회(추천)
    @Query("SELECT pl.post.id FROM PostLike pl WHERE pl.member.id IN :memberIds")
    List<Long> findPostIdsLikedByMembers(List<Long> memberIds);

    // 회원 좋아요 목록
    List<PostLike> findByMemberId(Long memberId);
}
