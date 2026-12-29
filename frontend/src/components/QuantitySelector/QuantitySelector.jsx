import { LuMinus, LuPlus } from "react-icons/lu";
import styles from "./QuantitySelector.module.css";

function QuantitySelector({ quantity, setQuantity }) {
  const decreaseQuantity = () => {
    if (quantity > 1) {
      setQuantity(quantity - 1);
    }
  };

  const increseQuantity = () => {
    setQuantity(quantity + 1);
  };

  return (
    <div className={styles.quantityBtn}>
      <button onClick={decreaseQuantity}>
        <LuMinus />
      </button>
      <span>{quantity}</span>
      <button onClick={increseQuantity}>
        <LuPlus />
      </button>
    </div>
  );
}

export default QuantitySelector;
