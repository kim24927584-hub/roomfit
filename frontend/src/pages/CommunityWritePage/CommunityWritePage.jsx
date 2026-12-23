
import { useNavigate } from "react-router-dom"
import styles from "./CommunityWritePage.module.css"
import Heading from "@/components/Heading/Heading"
function CommunityWritePage() {
  const navigation = useNavigate();

  return (
    <div className={styles.container}>
      <Heading 
      engTitle={"COMMUNITY"} 
      subTitle={"커뮤니티 글쓰기"} 
      description={"공간에 담긴 취향과 이야기를 Roomfit에 공유해 보세요."}
      />
      <p>자유게시판</p>
      <form action="" className={styles.formBox}>
        
        <div>
          <label htmlFor="title">
            게시글 제목
          </label>
          <input id="title" type="text" className={styles.interiorInput} placeholder="제목을 입력해주세요"/>
        </div>
        <div>
          <label htmlFor="content">
            내용 작성
          </label>
          <textarea name="" id="content" placeholder="공간을 꾸미며 발견한 나만의 팁이나 이야기를 남겨보세요"></textarea>
        </div>
        <div className={styles.actionBox}>
          <button className="btnPrimary" type="button" onClick={()=>navigation("/community")}>취소</button>
          <button className="btnPrimary">게시글 등록</button>
        </div>
      </form>
      
    </div>
  )
}

export default CommunityWritePage