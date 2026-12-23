import styles from "./CardSection.module.css";
import Card from "./Card";

function CardSection({ cardData, className }) {
  return (
    <section className={`${styles.cardSection} ${className || ""}`}>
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
