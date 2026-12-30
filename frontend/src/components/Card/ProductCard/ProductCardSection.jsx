import styles from "./ProductCardSection.module.css";
import ProductCard from "./ProductCard";

function ProductCardSection({cardData}) {
  return (
    <section className={styles.cardSection}>
      {cardData.map((item) => (
        <ProductCard
          key={item.id}
          image={item.imagePath}
          category={item.styleLabel}
          name={item.name}
          price={item.price}
          rating={item.avgRating}
        />
      ))}
    </section>
  )
}

export default ProductCardSection