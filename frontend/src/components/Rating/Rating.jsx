import styles from "./Rating.module.css";

function Rating({ rating, className }) {
  return (
    <div className={`${styles.rating} ${className || ""} `}>
      <div className={styles.stars}>
        <span>☆☆☆☆☆</span>
        <span className={styles.filled} style={{ width: `${(rating / 5) * 100}%` }}>★★★★★</span>
      </div>
    </div>
  );
}

export default Rating;
