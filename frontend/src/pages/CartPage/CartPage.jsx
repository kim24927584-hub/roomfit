import Heading from "@/components/Heading/Heading";
import item from "@/assets/vase.png";
import styles from "./CartPage.module.css";
import CartItem from "@/components/CartItem/CartItem";
import { useState } from "react";
import { Link } from "react-router-dom";
import { SquareArrowLeftEnter } from "lucide-react";

function CartPage() {
  const deliveryCharge = 3000;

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

  // +, - 버튼 클릭 시 수량 변경
  const handleQuantity = (id, amount) => {
    setCartItem((cart) =>
      cart.map((item) =>
        item.id === id ? { ...item, quantity: item.quantity + amount } : item,
      ),
    );
  };

  // 제품 총 수량 계산
  const totalQuantity = cartItem.reduce(
    (total, item) => total + item.quantity,
    0,
  );

  // 삭제 버튼 클릭 시 제품 삭제
  const handleDeleteItem = (id) => {
    setCartItem((prev) => prev.filter((item) => item.id !== id));
  };

  // 총 금액
  const paymentAmount = cartItem.reduce(
    (total, item) => total + item.price * item.quantity,
    0,
  );
  return (
    <>
      {/* 왼쪽 상품 정보 */}
      <div className={styles.cartHeading}>
        <Heading engTitle={"YOUR SHOPPING BAG"} subTitle={"장바구니"} />
        <Link to="/shop" className={styles.goOnShop}>
          <SquareArrowLeftEnter size={18} />
          쇼핑 계속하기
        </Link>
      </div>
      <section className={styles.cart}>
        <div className={styles.cartInfo}>
          <div className={styles.cartHeader}>
            <span className={styles.infotitle}>상품 정보</span>
            <span className={styles.cartAmount}>
              {cartItem.length === 0
                ? "장바구니에 담긴 제품이 없어요."
                : `상품 ${cartItem.length}개 · 총 ${totalQuantity}개`}
            </span>
          </div>
          <div className={styles.itemList}>
            {/* 장바구니에 담은 주문 목록 가져오기 */}
            {cartItem.map((item) => (
              <CartItem
                key={item.id}
                item={item}
                handleQuantity={handleQuantity}
                handleDeleteItem={handleDeleteItem}
              />
            ))}
          </div>
        </div>
        {/* 오른쪽 주문 합계 */}
        <aside className={styles.orderInfo}>
          <caption>주문 요약</caption>
          <table className={styles.infoTable}>
            <tbody>
              <tr>
                <td className={styles.priceTag}>총 상품 금액</td>
                <td className={styles.priceInfo}>
                  {paymentAmount.toLocaleString()}원
                </td>
              </tr>
              <tr className={styles.priceBorder}>
                <td className={styles.priceTag}>배송비</td>
                <td className={styles.priceInfo}>
                  {paymentAmount >= 70000 ? 0 : deliveryCharge.toLocaleString()}
                  원
                </td>
              </tr>
              <tr className={styles.total}>
                <td className={styles.totaltag}>총 결제 금액</td>
                <td className={styles.totalPrice}>
                  {paymentAmount >= 70000
                    ? paymentAmount.toLocaleString()
                    : (paymentAmount + 3000).toLocaleString()}
                  원
                </td>
              </tr>
            </tbody>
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
