import React from 'react'
import styles from "./FindIdPage.module.css"
function FindIdPage() {
  return (
    <div>
        <h1 className={styles.title}>아이디 찾기</h1>
        <div className={styles.form}>
            <input  type="text" placeholder='이름'/>
            <input  type="email" placeholder='이메일'/>
            <button className="btnPrimarySmall">찾기</button>
        </div>
    </div>
  )
}

export default FindIdPage