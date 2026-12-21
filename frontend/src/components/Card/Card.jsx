import styles from "./Card.module.css";

function Card({ image, category, title, author, likes }) {
  return (
    <article className={styles.card}>
      <div className={styles.cardtop}>
        <img src={image} alt="" />
      </div>
      <div className={styles.cardBottom}>
        <span className={styles.category}>{category}</span>
        <h3 className={styles.title}>{title}</h3>
        <div className={styles.authorLikes}>
          <span>{author}</span>
          <span>♡ {likes}</span>
        </div>
      </div>
    </article>
  );
}

export default Card;
