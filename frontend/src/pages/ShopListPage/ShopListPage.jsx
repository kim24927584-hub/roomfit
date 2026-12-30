import Heading from "@/components/Heading/Heading";
import styles from "./ShopListPage.module.css";
import Category from "@/components/Category/Category";
import { useEffect, useState } from "react";
import item from "@/assets/vase.png";
import ProductCardSection from "@/components/Card/ProductCard/ProductCardSection";
import axios from "axios";
import Paging from "@/components/Paging/Paging";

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
    category: "오브제",
    name: "오브 세라믹 화병",
    price: 38000,
    rating: 4.9,
  },
  {
    id: 2,
    image: item,
    category: "조명",
    name: "모노 테이블 램프",
    price: 59000,
    rating: 4.8,
  },
  {
    id: 3,
    image: item,
    category: "패브릭",
    name: "네이처 린넨 쿠션",
    price: 29000,
    rating: 4.7,
  },
  {
    id: 4,
    image: item,
    category: "테이블웨어",
    name: "윌넛 오벌 트레이",
    price: 32000,
    rating: 4.9,
  },
  {
    id: 5,
    image: item,
    category: "패브릭",
    name: "세이지 니트 블랭킷",
    price: 45000,
    rating: 4.8,
  },
  {
    id: 6,
    image: item,
    category: "테이블웨어",
    name: "포그 스톤웨어 볼",
    price: 24000,
    rating: 4.7,
  },
  {
    id: 7,
    image: item,
    category: "오브제",
    name: "오크 프레임 아트",
    price: 36000,
    rating: 4.8,
  },
  {
    id: 8,
    image: item,
    category: "조명",
    name: "엠버 글라스 캔들",
    price: 26000,
    rating: 4.9,
  },
];

function ShopListPage() {
  const [activeCategory, setActiveCategory] = useState("전체");
  const [sortCondition, setSortCondition] = useState("recommendation");
  const [products, setProducts] = useState([]);
  const [totalPages, setTotalPages] = useState();
  const getProduct = async(page = 0) => { // 페이지 번호 매개변수로 받기
    try {
      // 현재 페이지 데이터 구하기
      const res = await axios.get("/api/shop");
      const productData = res.data;
      const startIndex = page * 12;
      const endIndex = startIndex + 12;
      const nowPageProducts = productData.slice(startIndex, endIndex);
      setProducts(nowPageProducts);
      // 전체 페이지수 구하기
      setTotalPages((productData.length / 12) + 1);
    } catch (error) {
      console.dir(error);
    }
  }
  const filteredCards = shopCard.filter(
    (card) => activeCategory === "전체" || card.category === activeCategory,
  );

  const sortedByCards = [...filteredCards].sort((a, b) => {
    if (sortCondition === "recommendation") {
      return b.rating - a.rating;
    }

    if (sortCondition === "high-price") {
      return b.price - a.price;
    }

    if (sortCondition === "low-price") {
      return a.price - b.price;
    }
  });
  useEffect(() => {
    getProduct();
  }, [])
  return (
    <section>
      <Heading
        engTitle={"THE ROOMFIT SHOP"}
        subTitle={"소품 쇼핑"}
        description={"공간에 오래 두고 싶은 소품을 골라보세요."}
      />
      <div className={styles.shopList}>
        {/* <Category
          categories={categories}
          activeCategory={activeCategory}
          setActiveCategory={setActiveCategory}
        /> */}
        <div className={styles.shopFilter}>
          <span>상품</span>
          <select
            value={sortCondition}
            onChange={(e) => setSortCondition(e.target.value)}
            className={styles.itemFilter}
          >
            <option value="recommendation">추천순</option>
            <option value="high-price">가격 높은 순</option>
            <option value="low-price">가격 낮은 순</option>
          </select>
        </div>
      </div>
      <ProductCardSection cardData={products} />
      <Paging totalPages={totalPages} switchPage={getProduct}/>
    </section>
  );
}

export default ShopListPage;
