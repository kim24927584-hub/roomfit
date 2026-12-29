import axios from "axios";
import styles from "./ChangePwPage.module.css"
import { useState } from "react";
import { useNavigate } from "react-router-dom";
function ChangePwPage() {
  const [loginId, setLoginId] = useState("");
  const [email, setEmail] = useState("");
  const [newPassword, setNewPassword] = useState("");
  const navigate = useNavigate();
  const emailRegex = /^[^\s@]+@[^\s@]+/

  const reqChangePassword = async (e) => {
    e.preventDefault();
    try{
      const res = await axios.post("/api/auth/find-pw", {
        loginId, email, newPassword
      })
      alert(res.data.message);
      navigate("/");
    } catch (error) {
      alert(error.response.data.message);
    }
  }
  return (
    <div>
        <form className={styles.form} onSubmit={(e) => reqChangePassword(e)}>
            <h1 className={styles.title}>비밀번호 변경</h1>

            <input  
            type="text" 
            placeholder='아이디'
            value={loginId}
            onChange={(e) => setLoginId(e.target.value)}
            required
            />
            <input  
            type="email" 
            placeholder='이메일'
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
            />
            {email !== "" && !emailRegex.test(email) && <p>이메일 형식에 맞춰주세요</p>}
            <input  
            type="text" 
            placeholder='새로운 비밀번호'
            value={newPassword}
            onChange={(e) => setNewPassword(e.target.value)}
            required
            />
            <button className="btnPrimarySmall">변경</button>
        </form>
    </div>
  )
}

export default ChangePwPage