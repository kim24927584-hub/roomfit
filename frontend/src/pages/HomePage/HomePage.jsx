import styles from "./HomePage.module.css";
import CardSection from "@/components/Card/CardSection";

function HomePage() {
  return (
    <div>
        <span className={styles.engTitle}>THE ROOM EDIT</span>
        <h2 className={styles.title}>인기 인테리어</h2>
      <CardSection />
    </div>
  );
}

export default HomePage;
