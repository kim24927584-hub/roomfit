import styles from "./ChangePwPage.module.css"
function ChangePwPage() {
  return (
    <div>
        <div className={styles.form}>
            <h1 className={styles.title}>비밀번호 번경</h1>

            <input  type="text" placeholder='아이디'/>
            <input  type="password" placeholder='비밀번호'/>
            <input  type="password" placeholder='비밀번호 확인'/>
            <button className="btnPrimarySmall">변경</button>
        </div>
    </div>
  )
}

export default ChangePwPage