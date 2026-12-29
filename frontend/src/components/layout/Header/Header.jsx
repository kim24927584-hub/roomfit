import { Link, useNavigate } from "react-router-dom";
import styles from "./Header.module.css";
import homeLogo from "@/assets/home.svg";
import cart from "@/assets/cart.svg";
import { useAuth } from "@/auth";

function Header() {
  const {user, logout} = useAuth();
  const navigate = useNavigate();
  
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
              {user === undefined && <li><span>불러오는중</span></li>}
              {user === null && (
                <>
                  <li><Link to="/login">로그인</Link></li> 
                  <li><Link to="/register">회원가입</Link></li>
                </>
                )}
              {user && (
                <>
                <li><span onClick={() => {navigate("/mypage")}}>{user.nickname} 님</span></li> 
                <li><span onClick={() => {logout()}}>로그아웃</span></li>
                </>
                )}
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
