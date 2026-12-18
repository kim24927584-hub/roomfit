import React from 'react'
import styles from './RegisterPage.module.css'
function RegisterPage() {
  return (
    <div>
        <h1 className={styles.title}>회원가입</h1>
        <div className={styles.form}>

            <input type="text" placeholder='아이디'/>
            <input type="password" placeholder='비밀번호'/>
            <input type="password" placeholder='비밀번호 확인'/>
            <input type="text" placeholder='이름'/>
            <input type="text" placeholder='닉네임'/>
            <input type="email" placeholder='이메일'/>
            <input type="tel" placeholder='전화'/>
            <select name="gender" defaultValue={""} >
                <option value="">성별 선택</option>
                <option value="M" >남</option>
                <option value="W">여</option>
            </select>
            <button className='btnPrimarySmall'>가입</button>
        </div>
    </div>
  )
}

export default RegisterPage