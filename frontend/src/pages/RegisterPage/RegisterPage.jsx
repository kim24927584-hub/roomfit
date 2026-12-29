import { useState } from 'react'
import styles from './RegisterPage.module.css'
import axios from 'axios';
import { useNavigate } from 'react-router-dom';
function RegisterPage() {
  const navigate = useNavigate();
  const [loginId, setLoginId] = useState("");
  const [password, setPassword] = useState("");
  const [passwordConfirm, setPasswordConfirm] = useState("");
  const [name, setName] = useState("");
  const [nickname, setNickname] = useState("");
  const [email, setEmail] = useState("");

  const [errorMessage, setErrorMessage] = useState("");

  const requestRegister = async (e) => {
    e.preventDefault();

    
    try{
      const res = await axios.post("/api/auth/register", {
        loginId, password, passwordConfirm, name, nickname, email
      })
      alert(res.data.message);
      navigate("/login")
      
    } catch (error) {
      console.dir(error.response.data.message)
      setErrorMessage(error.response.data.message)
    }
    
  }

  const emailRegex = /^[^\s@]+@[^\s@]+/

  return (
    <div>
        
        <form className={styles.form} onSubmit={(e) => requestRegister(e)}>
            <h1 className={styles.title}>회원가입</h1>
            {errorMessage && <div className={styles.danger}>{errorMessage}</div>}
            <input 
            type="text" 
            placeholder='아이디'
            value={loginId} 
            onChange={(e) => setLoginId(e.target.value)}
            minLength={4}
            required 
            />
            <input 
            type="password"
            placeholder='비밀번호'
            value={password} 
            onChange={(e) => setPassword(e.target.value)}
            minLength={4}
            required 
            />
            <input 
            type="password"
            placeholder='비밀번호 확인'
            value={passwordConfirm} 
            onChange={(e) => setPasswordConfirm(e.target.value)}
            minLength={4}
            required 
            />
            {passwordConfirm !== "" && (password !== passwordConfirm) && <p>비밀번호가 일치하지 않아요</p>}
            <input 
            type="text" 
            placeholder='이름'
            value={name} 
            onChange={(e) => setName(e.target.value)}
            required
            />
            <input 
            type="text" 
            placeholder='닉네임'
            value={nickname} 
            onChange={(e) => setNickname(e.target.value)}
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
            <input type="tel" placeholder='전화'/>
            <select name="gender" defaultValue={""} >
                <option value="">성별 선택</option>
                <option value="M" >남</option>
                <option value="W">여</option>
            </select>
            <button 
            className='btnPrimarySmall'
            >가입</button>
        </form>
    </div>
  )
}

export default RegisterPage