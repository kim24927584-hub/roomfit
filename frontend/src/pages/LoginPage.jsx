import { Link } from "react-router-dom"
import styles from "./LoginPage.module.css"

function LoginPage() {
  return (
    <div className={styles.form}>
        <h1 className={styles.title}>로그인</h1>
        <div className={styles.input_box}>
          <input type="text" placeholder='아이디'/>
          <input type="password" placeholder='비밀번호'/>
          <button className='btnPrimarySmall'>로그인</button>

          <div className={styles.actions}>
            <p className={styles.action}>
              <Link to={"/register"}>회원가입</Link> · 
              <Link to={"/find-id"}>아이디 찾기</Link> · 
              <Link to={"/change-pw"}> 비밀번호 재설정</Link>
            </p>
          </div>
        </div>
        
        
        
    </div>
  )
}

export default LoginPage