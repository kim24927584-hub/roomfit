import { LuMinus, LuPlus } from "react-icons/lu";
import styles from "./QuantitySelector.module.css";

function QuantitySelector({ quantity, setQuantity, className }) {
  const decreaseQuantity = () => {
    if (quantity > 1) {
      setQuantity(-1);
    }
  };

  const increseQuantity = () => {
    setQuantity(1);
  };

  return (
    <div className={`${styles.quantityBtn} ${className || ""}`}>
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
