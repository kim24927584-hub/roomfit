import { Link } from "react-router-dom";
import styles from "./InteriorListPage.module.css";
import Heading from "@/components/Heading/Heading";
import CardSection from "@/components/Card/InteriorCard/CardSection";
import { useEffect, useState } from "react";
import Category from "@/components/Category/Category";
import axios from "axios";
import Paging from "@/components/Paging/Paging";


function InteriorListPage() {
  const [activeCategory, setActiveCategory] = useState("");
  const [interiorPosts, setInteriorPosts] = useState([]);
  const [interiorStyles, setInteriorStyles] = useState([]);
  const [totalPages, setTotalPages] = useState();
  const getMeta = async () => {
    try{
      const res = await axios.get("/api/meta");
      setInteriorStyles(res.data.styles);
      console.dir(res.data.styles)
    } catch (error) {
      alert(error)
    }
  }
  const getInteriorList = async (pageNum = 0) => {
    try{
      const res = await axios.get("/api/interior", {
        params: {
          page: pageNum,
          style: activeCategory
        }
      });
      setInteriorPosts( res.data.content);
      setTotalPages(res.data.totalPages);
    } catch (error ){
      alert(error);
    }
  }

  useEffect(() => {
    getInteriorList();
    getMeta();
  },[activeCategory])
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
      <CardSection cardData={interiorPosts} className={styles.cardGrid} />
      <Paging totalPages={totalPages} switchPage={getInteriorList}/>
    </section>
  );
}

export default InteriorListPage;
