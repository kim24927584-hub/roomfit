import styles from "./SubTitle.module.css";

function SubTitle({engTitle, subTitle}) {
  return (
    <div className={styles.titleInner}>
                <span className={styles.engTitle}>{engTitle}</span>
                <h2>{subTitle}</h2>
              </div>
  )
}

export default SubTitle