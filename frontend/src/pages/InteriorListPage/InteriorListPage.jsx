import { Link } from "react-router-dom";
import styles from "./InteriorListPage.module.css";
import Heading from "@/components/Heading/Heading";
import CardSection from "@/components/Card/InteriorCard/CardSection";
import ex01 from "@/assets/ex01.png";
import { useEffect, useState } from "react";
import Category from "@/components/Category/Category";
import axios from "axios";

const categories = [
  {
    id: 1,
    label: "전체",
  },
  {
    id: 2,
    label: "모던",
  },
  {
    id: 3,
    label: "미니멀",
  },
  {
    id: 4,
    label: "북유럽",
  },
  {
    id: 5,
    label: "내추럴",
  },
];

const interiorCard = [
  {
    id: 1,
    image: ex01,
    category: "미니멀",
    title: "햇살이 머무는 미니멀 거실",
    author: "서윤",
    likes: 248,
  },
  {
    id: 2,
    image: ex01,
    category: "북유럽",
    title: "오크와 빛으로 채운 다이닝룸",
    author: "우드룸",
    likes: 186,
  },
  {
    id: 3,
    image: ex01,
    category: "내추럴",
    title: "하루의 끝을 포근하게, 린넨 침실",
    author: "소담",
    likes: 154,
  },
  {
    id: 4,
    image: ex01,
    category: "모던",
    title: "작은 집을 넓게 쓰는 거실 배치",
    author: "민하",
    likes: 96,
  },
  {
    id: 5,
    image: ex01,
    category: "미니멀",
    title: "창가 한 켠, 나만의 작업실",
    author: "정원",
    likes: 72,
  },
  {
    id: 6,
    image: ex01,
    category: "내추럴",
    title: "느긋한 아침을 위한 우드 키친",
    author: "해든",
    likes: 63,
  },
];

function InteriorListPage() {
  const [activeCategory, setActiveCategory] = useState("전체");
  const [interiorPosts, setInteriorPosts] = useState([]);
  const [interiorStyles, setInteriorStyles] = useState([]);

  const getMeta = async () => {
    try{
      const res = await axios.get("/api/meta");
      console.log(res.data.styles);
      setInteriorStyles(res.data.styles);
    } catch (error) {
      console.dir(error)
    }
  }
  const getInteriorList = async () => {
    try{
      const res = await axios.get("/api/interior");
      console.dir(res.data.content);
      setInteriorPosts( res.data.content);
    } catch (error ){
      console.dir(error);
    }
  }
  
  const filteredCards = interiorPosts.filter(
    (card) => activeCategory === "전체" || card.styleLabel === activeCategory,
  );

  useEffect(() => {
    getInteriorList();
    getMeta();
  },[])
  return (
    <section className={styles.interiorList}>
      <div className={styles.listTop}>
        <Heading
          engTitle={"ROOM GALLERY"}
          subTitle={"인테리어"}
          description={"다른 사람의 공간에서 내 취향을 발견해보세요."}
        />
        <Link to="/interior/write" className="btnPrimary">
          + 글쓰기
        </Link>
      </div>
      <div className={styles.listInfo}>
        <Category
          categories={interiorStyles}
          activeCategory={activeCategory}
          setActiveCategory={setActiveCategory}
        />
        <div className={styles.postCount}>게시글 48개</div>
      </div>
      <CardSection cardData={filteredCards} className={styles.cardGrid} />
    </section>
  );
}

export default InteriorListPage;
