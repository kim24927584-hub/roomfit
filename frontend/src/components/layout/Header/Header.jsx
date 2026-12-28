import { Link } from "react-router-dom";
import styles from "./Header.module.css";
import homeLogo from "@/assets/home.svg";
import cart from "@/assets/cart.svg";
import { useAuth } from "@/auth";

function Header() {
  const {user, logout} = useAuth();
  
  return (
    <header className={styles.header}>
      <div className="container">
        <div className={styles.headerInner}>
          <div className={styles.logo}>
            <Link to="/">
              <img src={homeLogo} alt="" />
              <h1>RoomFit</h1>
            </Link>
          </div>
          <nav className={styles.gnb}>
            <ul>
              <li>
                <Link to="/interior">인테리어</Link>
              </li>
              <li>
                <Link to="/community">커뮤니티</Link>
              </li>
              <li>
                <Link to="/shop">쇼핑</Link>
              </li>
              <li>
                <Link to="/recommend">맞춤추천</Link>
              </li>
            </ul>
          </nav>
          <div className={styles.userMenu}>
            <ul>
              <li>
              {user === undefined && <span>불러오는중</span>}
              {user === null && <Link to="/login">로그인</Link>}
              {user && <span onClick={() => logout()}>로그아웃</span>}
              </li>
              <li>
                <Link to="/register">회원가입</Link>
              </li>
              <li>
                <Link>
                  <img src={cart} alt="" />
                </Link>
              </li>
            </ul>
          </div>
        </div>
      </div>
    </header>
  );
}

export default Header;
