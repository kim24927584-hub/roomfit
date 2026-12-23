import { Link } from "react-router-dom";
import styles from "./ProductCard.module.css";

function ProductCard({ image, category, name, price, rating }) {
  return (
    <Link to="/ShopDetailPage/:id" className={styles.card}>
      <Link className={styles.cardtop}>
        <img src={image} alt="" />
      </Link>
      <div className={styles.cardBottom}>
        <span className={styles.category}>{category}</span>
        <h3 className={styles.name}>{name}</h3>
        <div className={styles.itemInfo}>
          <span className={styles.price}>{price.toLocaleString()}원</span>
          <span className={styles.rating}>★ {rating}</span>
        </div>
      </div>
    </Link>
  );
}

export default ProductCard;
