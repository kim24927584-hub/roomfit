import { Link } from "react-router-dom";
import styles from "./Card.module.css";

function Card({ image, category, title, author, likes }) {
  return (
    <Link to="/interior/:id" className={styles.card}>
      <div className={styles.cardTop}>
        <img src={image} alt="" />
      </div>
      <div className={styles.cardBottom}>
        <span className={styles.category}>{category}</span>
        <h3 className={styles.title}>{title}</h3>
        <div className={styles.authorLikes}>
          <span>{author}</span>
          <button>♡ {likes}</button>
        </div>
      </div>
    </Link>
  );
}

export default Card;
