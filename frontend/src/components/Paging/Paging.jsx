import styles from "./Paging.module.css"

function Paging({totalPages, switchPage}) {
  return (
    <div>
      <div className={styles.paging}>
        
        {Array.from({length: totalPages}, (_, i) => (
          <span key={i} onClick={() => switchPage(i)}>{i+1}</span>
        ))}
        
      </div>
    </div>
  )
}

export default Paging