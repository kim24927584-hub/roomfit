import styles from "./CardSection.module.css";
import Card from "./Card";

function CardSection({ cardData, className }) {
  return (
    <section className={`${styles.cardSection} ${className || ""}`}>
      {cardData.map((item) => (
        <Card
          key={item.id}
          image={item.thumbnailPath}
          category={item.styleLabel}
          title={item.title}
          author={item.authorNickname}
          likes={item.likeCount}
        />
      ))}
    </section>
  );
}

export default CardSection;
