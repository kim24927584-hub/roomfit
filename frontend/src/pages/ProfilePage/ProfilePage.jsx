import styles from "./ProfilePage.module.css"

function ProfilePage() {
  return (
    <div>
            <div className={styles.form}>
                <h1 className={styles.title}>취향프로필</h1>
                <input type="text" placeholder='평수'/>
                <input type="number" placeholder='예산(만원)'/>
                <select name="gender" defaultValue={""} >
                    <option value="">스타일 선택</option>
                    <option value="x" >미니멀리즘</option>
                </select>
                <input type="text" placeholder='생활'/>
                <input type="text" placeholder='수면'/>
                
                <div className={styles.checkBox}>
                    <label htmlFor="furniture">가구가 있다</label>
                    <input id="furniture" type="checkbox" />
                    
                </div>
                <button className='btnPrimarySmall'>저장하고 추천보기</button>
            </div>
        </div>
  )
}

export default ProfilePage