import { Link } from "react-router-dom";
import styles from "./HomePage.module.css";
import CardSection from "@/components/Card/InteriorCard/CardSection";
import livingroom from "@/assets/livingroom.png";
import Heading from "@/components/Heading/Heading";
import ex01 from "@/assets/ex01.png";
import axios from "axios";
import { useEffect, useState } from "react";

const homeCard = [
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
    category: "미니멀",
    title: "햇살이 머무는 미니멀 거실",
    author: "서윤",
    likes: 248,
  },
  {
    id: 3,
    image: ex01,
    category: "미니멀",
    title: "햇살이 머무는 미니멀 거실",
    author: "서윤",
    likes: 248,
  },
];

function HomePage() {
  const [popularPosts, setPopularPosts] = useState([]);
  const [recentlyPosts, setRecentlyPosts] = useState([]);
  const getInteriorPosts = async () => {
    try{
      const res = await axios.get("/api/interior");
      const content = res.data.content;
      // 좋아요순 상위 3개 게시물 구하기
      setPopularPosts([...content].sort((a, b) => b.likeCount - a.likeCount).slice(0,3))
      // 최근 3개 게시물 구하기
      setRecentlyPosts([...content].slice(0, 3));
    } catch (error) {
      console.dir(error)
    }
  }
  useEffect(() => {
    getInteriorPosts();
  }, [])
  return (
    <div className={styles.homePage}>
      <div className={styles.hero}>
        <div className={styles.heroAside}>
          <span className={styles.engTitle}>ROOMFIT / LIVING WELL</span>
          <h2>
            당신의 공간에
            <br />
            어울리는 특별한 감각
          </h2>
          <span className={styles.description}>
            일상에 취향을 더하는 인테리어 라이프스타일
          </span>
          <Link to="interior" className={`btnPrimary ${styles.around}`}>
            인테리어 둘러보기 {">"}
          </Link>
        </div>
        <div className={styles.heroBanner}>
          <img src={livingroom} alt="" />
        </div>
      </div>
      <section className={styles.s1}>
        <div className={styles.titleGroup}>
          <Heading engTitle={"THE ROOM EDIT"} subTitle={"인기 인테리어"} />
          <Link to="/interior" className={styles.viewAll}>
            전체보기 {">"}
          </Link>
        </div>
        <CardSection cardData={popularPosts} className={styles.cardFlex} />
      </section>

      <section className={styles.s2}>
        <div className={styles.titleGroup}>
          <Heading
            engTitle={"FRESH SPACES"}
            subTitle={"최신 인테리어 게시글"}
          />
          <Link to="/interior" className={styles.viewAll}>
            전체보기 {">"}
          </Link>
        </div>
        <CardSection cardData={recentlyPosts} className={styles.cardFlex} />
      </section>
      <section className={styles.s3}>
        <div className={styles.s3Inner}>
          <Heading
            engTitle={"MADE FOR YOUR SPACE"}
            subTitle={"내 취향에 맞는 공간을 찾아보세요"}
            description={
              "좋아하는 스타일을 바탕으로 공간과 소품을 추천해 드려요."
            }
          />
          <Link to="/recommend" className="btnPrimary">
            맞춤 추천 받기 {">"}
          </Link>
        </div>
      </section>
    </div>
  );
}

export default HomePage;
