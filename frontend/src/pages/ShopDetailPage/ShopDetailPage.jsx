import Heading from "@/components/Heading/Heading";
import styles from "./ShopDetailPage.module.css";
import vase1 from "@/assets/vase1.png";
import { useState } from "react";

const product = {
  id: 1,
  category: "오브제",
  name: "오브 세라믹 화병",
  price: 38000,
  rating: 4.9,
  description:
    "손으로 빚은 부드러운 곡선과 매트한 아이보리 질감이 돋보이는 화병입니다. 꽃 한 줄기를 꽂거나, 오브제 단독으로 두어도 공간에 차분한 느낌을 더합니다.",
  color: "아이보리",
  about: "세라믹 · 지름 14cm × 높이 19cm",
};

function ShopDetailPage() {
  const [quantity, setQuantity] = useState(1);

  const decreaseQuantity = () => {
    if (quantity > 1) {
      setQuantity(quantity - 1);
    }
  };

  const increseQuantity = () => {
    setQuantity(quantity + 1);
  };
  return (
    <>
      <section className={styles.s1}>
        <div className={styles.mainImg}>
          <img src={vase1} alt="" />
        </div>
        <div className={styles.proInfo}>
          <Heading
            engTitle={`${product.category} / ${product.id}`}
            subTitle={product.name}
          />
          <div className={styles.rating}>{product.rating} · 리뷰 28개</div>
          <div className={styles.price}>{product.price.toLocaleString()}원</div>
          <div className={styles.description}>{product.description}</div>
          <div className={styles.infowrapper}>
            <table className={styles.infoContent}>
              <tbody>
                <tr>
                  <td>색상</td>
                  <td>{product.color}</td>
                </tr>
                <tr>
                  <td>소재 및 크기</td>
                  <td>{product.about}</td>
                </tr>
                <tr>
                  <td>배송</td>
                  <td>3000원 · 70,000원 이상 구매 시 무료</td>
                </tr>
              </tbody>
            </table>
          </div>
          <div className={styles.quantity}>
            수량
            <button onClick={decreaseQuantity}>-</button>
            <span>{quantity}</span>
            <button onClick={increseQuantity}>+</button>
          </div>
          <div className={styles.btnArea}>
            <button className={`${styles.addToCartBtn} btnSecondary`}>
              장바구니 담기
            </button>
            <button className={`${styles.buyNowBtn} btnPrimarySmall`}>
              바로 구매
            </button>
          </div>
        </div>
      </section>
    </>
  );
}

export default ShopDetailPage;
