import { Link } from "react-router-dom";
import QuantitySelector from "../QuantitySelector/QuantitySelector";
import styles from "./CartItem.module.css";

function CartItem({ item, handleQuantity }) {
  return (
    <article className={styles.item}>
      <div className={styles.itemImg}>
        <img src={item.img} alt={item.name} />
      </div>
      <div className={styles.itemInfo}>
        <div className={styles.itemInfoTop}>
          <Link to={`/shop/detail/${item.id}`}>{item.name}</Link>
          <button type="button" className={styles.deleteBtn}>
            삭제
          </button>
        </div>
        <span className={styles.color}>옵션 : {item.color}</span>
        <div className={styles.itemInfoBottom}>
          <QuantitySelector
            quantity={item.quantity}
            setQuantity={(amount) => handleQuantity(item.id, amount)}
            className={styles.quantitySize}
          />
          <span>{(item.price * item.quantity).toLocaleString()}원</span>
        </div>
      </div>
    </article>
  );
}

export default CartItem;
