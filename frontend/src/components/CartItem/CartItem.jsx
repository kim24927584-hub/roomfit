import { Link } from "react-router-dom";
import QuantitySelector from "../QuantitySelector/QuantitySelector";
import styles from "./CartItem.module.css";

function CartItem({ item, handleQuantity, handleDeleteItem }) {
  return (
    <article className={styles.item}>
      <div className={styles.itemImg}>
        <img src={item.img} alt={item.name} />
      </div>
      <div className={styles.itemInfo}>
        <div className={styles.itemInfoTop}>
          <Link to={`/shop/detail/${item.id}`} className={styles.itemName}>
            {item.name}
          </Link>
          <button
            type="button"
            className={styles.deleteBtn}
            onClick={() => handleDeleteItem(item.id)}
          >
            삭제
          </button>
        </div>
        <span className={styles.itemColor}>옵션 : {item.color}</span>
        <div className={styles.itemInfoBottom}>
          <QuantitySelector
            quantity={item.quantity}
            setQuantity={(amount) => handleQuantity(item.id, amount)}
            className={styles.quantitySize}
          />
          <span className={styles.itemPrice}>
            {(item.price * item.quantity).toLocaleString()}원
          </span>
        </div>
      </div>
    </article>
  );
}

export default CartItem;
