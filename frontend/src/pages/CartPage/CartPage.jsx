import Heading from "@/components/Heading/Heading";
import item from "@/assets/vase.png";
import styles from "./CartPage.module.css";
import CartItem from "@/components/CartItem/CartItem";
import { useState } from "react";

function CartPage() {
  const [cartItem, setCartItem] = useState([
    {
      id: 1,
      img: item,
      name: "오브 세라믹 화병",
      color: "아이보리",
      price: 38000,
      quantity: 1,
    },
    {
      id: 2,
      img: item,
      name: "모노 테이블 램프",
      color: "웜 아이보리",
      price: 59000,
      quantity: 1,
    },
  ]);

  const handleQuantity = (id, amount) => {
    setCartItem((cart) =>
      cart.map((item) =>
        item.id === id ? { ...item, quantity: item.quantity + amount } : item,
      ),
    );
  };

  return (
    <>
      <div className={styles.cartHeading}>
        <Heading
          engTitle={"YOUR SHOPPING BAG"}
          subTitle={"장바구니"}
          description={"담아둔 소품 2개"}
        />
      </div>
      <section className={styles.cart}>
        <div className={styles.cartInfo}>
          <div className={styles.cartHeader}>
            <span className={styles.infotitle}>상품 정보</span>
            <span className={styles.cartAmount}>선택한 상품 2개</span>
          </div>
          <div className={styles.itemList}>
            {cartItem.map((item) => (
              <CartItem
                key={item.id}
                item={item}
                handleQuantity={handleQuantity}
              />
            ))}
          </div>
        </div>
        <aside className={styles.orderInfo}>
          <caption>주문 요약</caption>
          <table className={styles.infoTable}>
            <tr>
              <td className={styles.priceTag}>총 상품 금액</td>
              <td className={styles.priceInfo}>97,000원</td>
            </tr>
            <tr className={styles.priceBorder}>
              <td className={styles.priceTag}>배송비</td>
              <td className={styles.priceInfo}>0원</td>
            </tr>
            <tr className={styles.total}>
              <td className={styles.totaltag}>총 결제 금액</td>
              <td className={styles.totalPrice}>97,000원</td>
            </tr>
          </table>
          <div className={`${styles.orderBtn} btnPrimary`}>주문하기</div>
          <div className={styles.deliveryOption}>
            70,000원 이상 구매로 무료 배송이 적용됐어요.
          </div>
        </aside>
      </section>
    </>
  );
}

export default CartPage;
