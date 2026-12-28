import { Link, useNavigate } from "react-router-dom"
import styles from "./LoginPage.module.css"
import { useAuth } from "@/auth"
import { useState } from "react";

function LoginPage() {
  const {login, refresh} = useAuth();
  const navigate = useNavigate();

  const [id, setId] = useState("");
  const [password, setPassword] = useState("");
  const [errorMsg, setErrorMsg] = useState();
  
  const loginProcess = async () => {
    try{
      await login(id, password);
      refresh();
      navigate("/")
      
    }catch (error) {
      setErrorMsg(error.response.data.message);
    }
    
  }
  return (
    <div className={styles.form}>
        <h1 className={styles.title}>로그인</h1>
        <div className={styles.input_box}>
          {errorMsg && <div className={styles.danger}>{errorMsg}</div>}
          <input type="text" placeholder='아이디' value={id} onChange={(e) => setId(e.target.value)}/>
          <input type="password" placeholder='비밀번호' value={password} onChange={(e) => setPassword(e.target.value)}/>
          <button className='btnPrimarySmall' onClick={() => loginProcess()} type="button">로그인</button>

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