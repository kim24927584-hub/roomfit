import styles from "./Heading.module.css";

function Heading({engTitle, subTitle, description}) {
  return (
    <div className={styles.titleInner}>
                <span className={styles.engTitle}>{engTitle}</span>
                <h2>{subTitle}</h2>
                {description && <span className={styles.description}>{description}</span>}
              </div>
  )
}

export default Heading