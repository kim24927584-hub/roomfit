import Heading from "@/components/Heading/Heading";
import item from "@/assets/vase.png";
import styles from "./CartPage.module.css";
import CartItem from "@/components/CartItem/CartItem";

const cartItem = [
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
];

function CartPage() {
  return (
    <>
      <Heading
        engTitle={"YOUR SHOPPING BAG"}
        subTitle={"장바구니"}
        description={"담아둔 소품 2개"}
      />
      <section className={styles.cart}>
        <div className={styles.cartInfo}>
          <div className={styles.cartHeader}>
            <span>상품 정보</span>
            <span>선택한 상품 2개</span>
          </div>
          <div className={styles.itemList}>
            {cartItem.map((item) => (
              <CartItem
                key={item.id}
                img={item.img}
                name={item.name}
                color={item.color}
                quantity={item.quantity}
              />
            ))}
          </div>
        </div>
        <aside className={styles.orderInfo}></aside>
      </section>
    </>
  );
}

export default CartPage;
