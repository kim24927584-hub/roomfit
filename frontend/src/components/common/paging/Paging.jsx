import styles from "./Paging.module.css"

function Paging() {
  return (
    <div>
      <div className={styles.paging}>
        <span>{"<"}</span>
        <span>1</span>
        <span>2</span>
        <span>3</span>
        <span>{">"}</span>
      </div>
    </div>
  )
}

export default Paging