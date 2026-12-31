import Footer from "./Footer/Footer";
import Header from "./Header/Header";
import styles from "./Layout.module.css";

function Layout({ children }) {
  return (
    <div className={styles.layout}>
      <Header />
      <main className={`${styles.layoutBox} container`}>{children}</main>
      <Footer />
    </div>
  );
}

export default Layout;
