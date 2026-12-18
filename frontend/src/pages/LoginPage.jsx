import React from 'react'
import styles from "./LoginPage.module.css"

function LoginPage() {
  return (
    <div className={styles.form}>
        <h1 className={styles.title}>로그인</h1>
        <div className={styles.input_box}>
          <input type="text" className={styles.input} placeholder='아이디'/>
          <input type="password" className={styles.input} placeholder='비밀번호'/>
          <button className='btnPrimarySmall'>로그인</button>

          <div className={styles.actions}>
            <p className={styles.action}>회원가입 · 아이디 찾기 · 비밀번호 재설정</p>
          </div>
        </div>
        
        
        
    </div>
  )
}

export default LoginPage