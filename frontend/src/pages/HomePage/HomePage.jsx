import { Link } from "react-router-dom";
import styles from "./HomePage.module.css";
import CardSection from "@/components/Card/CardSection";
import livingroom from "@/assets/livingroom.png";

function HomePage() {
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
          <span className={styles.description}>일상에 취향을 더하는 인테리어 라이프스타일</span>
          <Link to="interior" className={`btnPrimary ${styles.around}`}>인테리어 둘러보기 {">"}</Link>
        </div>
        <div className={styles.heroBanner}>
          <img src={livingroom} alt="" />
        </div>
      </div>
      <section className={styles.s1}>
        <div className={styles.titleGroup}>
          <div className={styles.titleInner}>
            <span className={styles.engTitle}>THE ROOM EDIT</span>
            <h2>인기 인테리어</h2>
          </div>
          <Link to="/interior" className={styles.viewAll}>
            전체보기 {">"}
          </Link>
        </div>
        <CardSection />
      </section>

      <section className={styles.s2}>
        <div className={styles.titleGroup}>
          <div className={styles.titleInner}>
            <span className={styles.engTitle}>FRESH SPACES</span>
            <h2>최신 인테리어 게시글</h2>
          </div>
          <Link to="/interior" className={styles.viewAll}>
            전체보기 {">"}
          </Link>
        </div>
        <CardSection />
      </section>
    </div>
  );
}

export default HomePage;
