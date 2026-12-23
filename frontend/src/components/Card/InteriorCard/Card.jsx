import { Link } from "react-router-dom";
import styles from "./Card.module.css";

function Card({ image, category, title, author, likes }) {
  return (
    <article className={styles.card}>
      <div className={styles.cardtop}>
        <img src={image} alt="" />
      </div>
      <div className={styles.cardBottom}>
        <span className={styles.category}>{category}</span>
        <Link to="/interior/detail"><h3 className={styles.title}>{title}</h3></Link>
        <div className={styles.authorLikes}>
          <span>{author}</span>
          <button>♡ {likes}</button>
        </div>
      </div>
    </article>
  );
}

export default Card;
