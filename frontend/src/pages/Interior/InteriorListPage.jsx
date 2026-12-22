import { Link } from "react-router-dom";
import styles from "./InteriorListPage.module.css";
import Heading from "@/components/Heading/Heading";
import CardSection from "@/components/Card/CardSection";
import ex01 from "@/assets/ex01.png";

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
  {
    id: 4,
    image: ex01,
    category: "미니멀",
    title: "햇살이 머무는 미니멀 거실",
    author: "서윤",
    likes: 248,
  },
  {
    id: 5,
    image: ex01,
    category: "미니멀",
    title: "햇살이 머무는 미니멀 거실",
    author: "서윤",
    likes: 248,
  },
  {
    id: 6,
    image: ex01,
    category: "미니멀",
    title: "햇살이 머무는 미니멀 거실",
    author: "서윤",
    likes: 248,
  },
];

function InteriorListPage() {
  return (
    <section className={styles.interiorList}>
      <div className={styles.listTop}>
        <Heading
          engTitle={"ROOM GALLERY"}
          subTitle={"인테리어"}
          description={"다른 사람의 공간에서 내 취향을 발견해보세요."}
        />
        <Link to="#" className="btnPrimary">
          + 글쓰기
        </Link>
      </div>
      <div className={styles.listInfo}>
        <ul>
          {categories.map((category) => (
            <li key={category.id}>
              <button className="btnSecondary">{category.label}</button>
            </li>
          ))}
        </ul>
        <div className={styles.postCount}></div>
      </div>
      <CardSection cardData={interiorCard} className={styles.cardGrid} />
    </section>
  );
}

export default InteriorListPage;
