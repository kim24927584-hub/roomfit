import { Link } from "react-router-dom";
import styles from "./Footer.module.css";
import home from "@/assets/home.svg";

function Footer() {
  return (
    <footer className={styles.footer}>
      <div className="container">
        <div className={styles.footerInner}>
          <div className={styles.fTop}>
            <div className={styles.fTopInner}>
              <div className={styles.fLogo}>
                <Link to="/">
                  <img src={home} alt="logo" />
                  <h2>RoomFit</h2>
                </Link>
              </div>
              <p className={styles.fDescription}>
                일상에 취향을 더하는 인테리어 라이프스타일
              </p>
            </div>
            <div className={styles.fInfo}>
              <Link to="#">서비스 소개</Link>
              <Link to="#">이용약관</Link>
              <Link to="#">개인정보처리방침</Link>
            </div>
          </div>
          <p className={styles.fCopy}>
            &copy; 2026 RoomFit. All rights reserved.
          </p>
        </div>
      </div>
    </footer>
  );
}

export default Footer;
