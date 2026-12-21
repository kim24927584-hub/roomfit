import styles from "./Card.module.css";

function Card({ image, category, title, author, likes }) {
  return (
    <article className={styles.card}>
      <div className={styles.cardtop}><img src={image} alt="" /></div>
      <div className={styles.cardBottom}>
        <span>{category}</span>
        <h3>{title}</h3>
        <span>{author}</span>
        <span>{likes}</span>
      </div>
    </article>
  );
}

export default Card;
