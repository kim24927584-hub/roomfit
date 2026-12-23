
import { useNavigate } from "react-router-dom"
import styles from "./InteriorWritePage.module.css"
import Heading from "@/components/Heading/Heading"
function InteriorWritePage() {
  const navigation = useNavigate();

  return (
    <div className={styles.container}>
      <Heading 
      engTitle={"ROOM JOURNAL"} 
      subTitle={"인테리어 글쓰기"} 
      description={"공간에 담긴 취향과 이야기를 Roomfit에 공유해 보세요."}
      />
      <form action="" className={styles.formBox}>
        <div>
          <label htmlFor="title">
            게시글 제목
          </label>
          <input type="text" className={styles.interiorInput} placeholder="제목을 입력해주세요"/>
        </div>
        <div>
          <label htmlFor="interior-style">
            인테리어 스타일
          </label>
          <select  id="interior-style" defaultValue={""}>
            <option value="">스타일을 선택해주세요</option>
          </select>
        </div>
        <div>
          <label htmlFor="content">
            내용 작성
          </label>
          <textarea name="" id="content" placeholder="공간을 꾸미며 발견한 나만의 팁이나 이야기를 남겨보세요"></textarea>
        </div>
        <div>
          <label htmlFor="file">
            이미지 업로드
          </label>
          <input type="file" id="file" />
        </div>
        <div className={styles.actionBox}>
          <button type="button" className="btnPrimary" onClick={()=>navigation("/interior")}>취소</button>
          <button className="btnPrimary">게시글 등록</button>
        </div>
      </form>
      
    </div>
  )
}

export default InteriorWritePage