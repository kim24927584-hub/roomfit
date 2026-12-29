import styles from "./CartItem.module.css";

function CartItem({ img, name, color, price, quantity }) {
  return (
    <article className={styles.item}>
      <div className={styles.itemImg}>
        <img src={img} alt="" />
      </div>
      <div className={styles.itemInfo}>
        <span>{name}</span>
        <span>{color}</span>
        <span>{price}</span>
        <span>{quantity}</span>
      </div>
    </article>
  );
}

export default CartItem;
