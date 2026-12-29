import { useState } from "react"
import styles from "./FindIdPage.module.css"
import axios from "axios";
function FindIdPage() {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [foundId, setFoundId] = useState();
  const emailRegex = /^[^\s@]+@[^\s@]+/
  const reqFindId = async (e) => {
    e.preventDefault()
    try{
      const res = await axios.post("/api/auth/find-id", {
        name, email
      })
      setFoundId(res.data.loginId);
    } catch (error) {
      alert(error.response.data.message)
    }
  }
  return (
    <div>
        <form className={styles.form} onSubmit={(e) => reqFindId(e)}>
            <h1 className={styles.title}>아이디 찾기</h1>
            <input
              type="text"
              placeholder='이름'
              value={name}
              onChange={(e) => setName(e.target.value)}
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
            <button className="btnPrimarySmall">찾기</button>
            {foundId && 
              <p >
                회원님의 로그인 아이디: <span className={styles.foundIdBadge}>{foundId}</span>
              </p>
            }
        </form>
    </div>
  )
}

export default FindIdPage