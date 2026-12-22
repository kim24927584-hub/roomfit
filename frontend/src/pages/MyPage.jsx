import styles from "./MyPage.module.css"
import profileImg from "../assets/프로필.jpg"
function MyPage() {
  return (
    <div className={styles.container}>
      <div className={styles.topBorderBox}>
        <div className={styles.hBox}>
          <div className={styles.bgBox}>
            <div className={styles.topContent}>
              <img src={profileImg} alt="" />
              <span className={styles.topName}>김민성 99</span>
              <button className={`btnSecondary ${styles.withDrawalBtn} ` }>탈퇴</button>
            </div>
          </div>
        </div>
      </div>
      {/* 상단 끝  */}
      {/* 하단 시작 */}
      <div className={styles.bottomBorderBox}>
        {/* 회원정보 */}
          <div className={styles.userInfoBox}>
            <div className={styles.header}>
              <h1 className={styles.infoTitle}>회원정보</h1>
              <button className={`btnSecondary ${styles.infoEditBtn}`}>정보수정</button>
            </div>
            <div className={styles.infoBody}>
              <div className={styles.nickName}>
                <label htmlFor="nickname">닉네임</label>
                <input type="text" id="nickname"/>
              </div>
              <div className={styles.phone}>
                <label htmlFor="phone">전화번호</label>
                <input type="text" id="phone" />
              </div>
              <div className={styles.gender}>
                <label htmlFor="gender">성별</label>
                <select name="gender" defaultValue={""} id="gender">
                    <option value="">성별 선택</option>
                    <option value="M" >남</option>
                    <option value="W">여</option>
                </select>
              </div>
            </div>
          </div>
          {/* 취향 정보 */}
          <div className="tasteBox">
            <div className={styles.header}>
              <h1 className={styles.infoTitle}>취향정보</h1>
              <button className="tasteEditBtn"></button>
            </div>
            <div className={styles.infoBody}>
              <div className="space">
                <label htmlFor="space">평수<span className={styles.smallText}>m<sup>2</sup></span></label>
                <input type="text" id="space" />
              </div>
              <div className="style">
                <label htmlFor="style">스타일</label>
                <input type="text" id="style" />
              </div>
              <div className="furniture">
                <label htmlFor="furniture">가구</label>
                <input type="text" id="furniture" />
              </div>
              <div className="budget">
                <label htmlFor="budget">예산<span className={styles.smallText}>만원</span></label>
                <input type="text" id="budget" />
              </div>
              <div className="life">
                <label htmlFor="life">생활</label>
                <input type="text" id="life" />
              </div>
            </div>
          </div>
      </div>
    </div>
  )
}

export default MyPage