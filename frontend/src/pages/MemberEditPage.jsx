import React from 'react'
import styles from "./MemberEditPage.module.css"
function MemberEditPage() {
  return (
    <div className={styles.form}>
        <h1 className={styles.title}>회원정보 수정</h1>
          <input type="text" placeholder='닉네임'/>
          <input type="tel" placeholder='010-'/>
          

            <select name="gender" defaultValue={""} >
                <option value="">성별 선택</option>
                <option value="M" >남</option>
                <option value="W">여</option>
            </select>   
            <button className='btnPrimarySmall'>저장</button>
    </div>
  )
}

export default MemberEditPage