import styles from "./CommunityDetailPage.module.css"
import profileImg from "../assets/프로필.jpg"
import Heading from "@/components/Heading/Heading";

function CommunityDetailPage() {
  const images = [
    "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?w=800&q=80",
    "https://images.unsplash.com/photo-1493809842364-78817add7ffb?w=800&q=80",
  ];
  return (
    <div className={styles.container}>
      <Heading
        engTitle={"ROOM TOUR / MINIMAL"}
        subTitle={"이사 가는 방, 어떻게 꾸미면 좋을까요?"}
      />
      <span className="meta" >서윤 · 2026.12.12 · 조회 1,241</span>
      {/* 본문 내용----- */}
      <div className={styles.contentWrapper}>
        {images.map((src) => (
          <img key={src} src={src} alt="방 사진" className={styles.postImage} />
        ))}
        <p className={styles.content}>
          다음 달에 6평 원룸으로 이사 가요! 화이트랑 우드 톤으로 아늑하게 꾸미고 싶은데, 방이 좁아서 가구 배치가 고민이에요.
          침대는 창가 쪽에 두는 게 나을까요, 벽 쪽에 붙이는 게 나을까요? 좁은 방이 넓어 보이는 팁이나 추천하는 가구, 조명이 있으면 댓글로 알려 주세요. 😊
        </p>
      </div>
      <button className={`btnSecondary ${styles.btnLike}`}>♡ 좋아요 248</button>
{/* 댓글 ------ */}
      <div className={styles.commentWrapper}>
        <p className={styles.commentsCount}>댓글 5</p>
        <form className={styles.commentBox}>
          <textarea className={styles.textarea} placeholder="이 공간에 대한 이야기를 남겨보세요."></textarea>
          <button className={`btnPrimary ${styles.commentBtn}` }>댓글 등록</button>
        </form>
        <div>
          <div className={styles.commentCard}>
            <p className={styles.commentWriterName}>오늘의 무드</p>
            <p className={styles.commentContent}>햇살이 들어오는 시간이 정말 좋네요. 카멜색 의자가 거실의 포인트 같아요!</p>
          </div>
          <div className={styles.commentCard}>
            <p className={styles.commentWriterName}>우드룸</p>
            <p className={styles.commentContent}>린넨과 월넛 조합을 저희 집에서도 시도해 보고 싶어요.</p>
          </div>
        </div>
      </div>
    </div>
  )
}

export default CommunityDetailPage