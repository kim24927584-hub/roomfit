import styles from "./InteriorListPage.module.css";
import Heading from "@/components/Heading/Heading";

function InteriorListPage() {
  return (
    <section className={styles.InteriorList}>
      <Heading engTitle={"ROOM GALLERY"} subTitle={"인테리어"}/>

    </section>
  )
}

export default InteriorListPage