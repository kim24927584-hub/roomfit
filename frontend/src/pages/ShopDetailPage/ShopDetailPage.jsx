import Heading from "@/components/Heading/Heading";
import styles from "./ShopDetailPage.module.css";
import vase1 from "@/assets/vase1.png";
import vase2 from "@/assets/vase2.png";
import vase3 from "@/assets/vase3.png";
import vase4 from "@/assets/vase4.png";
import { useState } from "react";
import { LuMinus, LuPlus } from "react-icons/lu";
import { Link } from "react-router-dom";
import Rating from "@/components/Rating/Rating";
import ReviewCard from "@/components/ReviewCard/ReviewCard";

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

const reviews = [
  {
    id: 1,
    rating: 5,
    date: "2026.12.09",
    nickName: "편안한 집",
    content:
      "사진에서 본 것처럼 매트한 질감이 예뻐요. 빈 화병으로 선반에 두었는데도 공간이 차분해졌어요.",
  },

  {
    id: 2,
    rating: 4,
    date: "2026.12.05",
    nickName: "미니멀로그",
    content:
      "책상 옆에 두기 좋은 크기예요. 아이보리색이 은은해서 어떤 가구에도 자연스럽게 어울려요.",
  },

  {
    id: 3,
    rating: 5,
    date: "2026.12.07",
    nickName: "프로자취러",
    content: "색감도 예쁘고 디자인도 마음에 들어요.",
  },
];

const thumbnail = [vase1, vase2, vase3, vase4];

function ShopDetailPage() {
  const [quantity, setQuantity] = useState(1);
  const [activeImg, setActiveImg] = useState(thumbnail[0]);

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
        <div className={styles.imgWrapper}>
          <div className={styles.mainImg}>
            <img src={activeImg} alt="mian-img" />
          </div>
          <div className={styles.thumbnailList}>
            {thumbnail.map((img, index) => (
              <button
                key={index}
                onClick={() => setActiveImg(img)}
                className={styles.thumbnailImg}
              >
                <img src={img} alt={`thumbnail ${index + 1}`} />
              </button>
            ))}
          </div>
        </div>
        <div className={styles.proInfo}>
          <Heading
            engTitle={`${product.category} / ${product.id}`}
            subTitle={product.name}
          />
          <div className={styles.rating}>
            <Rating rating={product.rating} />
            {product.rating} · 리뷰 28개
          </div>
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
          <div className={styles.total}>
            <div className={styles.quantity}>
              <span>수량</span>
              <div className={styles.quantityBtn}>
                <button onClick={decreaseQuantity}>
                  <LuMinus />
                </button>
                <span>{quantity}</span>
                <button onClick={increseQuantity}>
                  <LuPlus />
                </button>
              </div>
            </div>
            <div className={styles.totalPrice}>
              {(quantity * product.price).toLocaleString()}원
            </div>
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
      <section className={styles.s2}>
        <div className={styles.reviewHeader}>
          <Heading engTitle={"CUSTOMER REVIEWS"} subTitle={"상품 리뷰"} />
          <Link to="#" className={styles.viewAll}>
            전체보기 {">"}
          </Link>
        </div>
        <div className={styles.s2Inner}>
          {reviews.map((review) => (
            <ReviewCard
              key={review.id}
              rating={review.rating}
              date={review.date}
              nickName={review.nickName}
              content={review.content}
            />
          ))}
        </div>
      </section>
    </>
  );
}

export default ShopDetailPage;
