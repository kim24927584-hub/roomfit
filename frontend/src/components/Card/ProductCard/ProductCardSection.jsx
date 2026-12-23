import styles from "./ProductCardSection.module.css";
import ProductCard from "./ProductCard";

function ProductCardSection({cardData}) {
  return (
    <section className={styles.cardSection}>
      {cardData.map((item) => (
        <ProductCard
          key={item.id}
          image={item.image}
          category={item.category}
          name={item.name}
          price={item.price}
          rating={item.rating}
        />
      ))}
    </section>
  )
}

export default ProductCardSection