import Rating from "../Rating/Rating";
import styles from "./ReviewCard.module.css";

function ReviewCard({ rating, date, nickName, content }) {
  return (
    <article className={styles.reviewCard}>
      <div className={styles.cardTop}>
          <Rating rating={rating}
          className={styles.size12} />
        <div className={styles.date}>{date}</div>
      </div>
      <div className={styles.nickName}>{nickName}</div>
      <div className={styles.content}>{content}</div>
    </article>
  );
}

export default ReviewCard;
