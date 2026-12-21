import styles from "./CardSection.module.css";
import Card from "./Card";
import ex01 from "@/assets/ex01.png";

function CardSection() {
  const cardData = [
    {
      id: 1,
      image: ex01,
      category: "미니멀",
      title: "햇살이 머무는 미니멀 거실",
      author: "서윤",
      likes: "248",
    },
    {
      id: 2,
      image: ex01,
      category: "미니멀",
      title: "햇살이 머무는 미니멀 거실",
      author: "서윤",
      likes: "248",
    },
    {
      id: 3,
      image: ex01,
      category: "미니멀",
      title: "햇살이 머무는 미니멀 거실",
      author: "서윤",
      likes: "248",
    },
  ];

  return (
    <section className={styles.cardSection}>
      {cardData.map((item) => (
        <Card
          key={item.id}
          image={item.image}
          category={item.category}
          title={item.title}
          author={item.author}
          likes={item.likes}
        />
      ))}
    </section>
  );
}

export default CardSection;
