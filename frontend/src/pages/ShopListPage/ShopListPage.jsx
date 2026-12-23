import Heading from "@/components/Heading/Heading";
import styles from "./ShopListPage.module.css";
import Category from "@/components/Category/Category";
import { useState } from "react";
import CardSection from "@/components/Card/InteriorCard/CardSection";
import item from "@/assets/vase.png";

const categories = [
  {
    id: 1,
    label: "전체",
  },
  {
    id: 2,
    label: "오브제",
  },
  {
    id: 3,
    label: "조명",
  },
  {
    id: 4,
    label: "패브릭",
  },
  {
    id: 5,
    label: "테이블웨어",
  },
];

const shopCard = [
  {
    id: 1,
    image: item,
    category: "미니멀",
    title: "오브 세라믹 화병",
    price: 38000,
    rationg: 4.9,
  },
];

function ShopListPage() {
  const [activeCategory, setActiveCategory] = useState("전체");
  return (
    <section>
      <Heading
        engTitle={"THE ROOMFIT SHOP"}
        subTitle={"소품 쇼핑"}
        description={"공간에 오래 두고 싶은 소품을 골라보세요."}
      />
      <div className={styles.shopList}>
        <Category
          categories={categories}
          activeCategory={activeCategory}
          setActiveCategory={setActiveCategory}
        />
        <div className={styles.shopFilter}>
          <span>상품</span>
          <select className={styles.itemFilter}>
            <option value="recommendation">추천순</option>
            <option value="high-price">가격 높은 순</option>
            <option value="low-price">가격 낮은 순</option>
          </select>
        </div>
      </div>
    </section>
  );
}

export default ShopListPage;
