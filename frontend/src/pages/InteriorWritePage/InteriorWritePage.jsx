
import { Navigate, useNavigate } from "react-router-dom"
import styles from "./InteriorWritePage.module.css"
import Heading from "@/components/Heading/Heading"
import { useAuth } from "@/auth";
import axios from "axios";
import { useEffect, useState } from "react";
function InteriorWritePage() {
  const {user} = useAuth();
  
  const [title, setTitle] = useState("");
  const [interiorStyle, setInteriorStyle] = useState("MINIMAL");
  const [content, setContent] = useState("");
  const [image, setImage] = useState();
  const [roomSize, setRoomSize] = useState(0);
  const [budget, setBudget] = useState(0);
  const [hasFurnitureTag, setHasFurnitureTag] = useState(false);
  
  const navigation = useNavigate();
  const createPosts = async (e) => {
    e.preventDefault();
    const formData = new FormData();
    formData.append("style", interiorStyle);
    formData.append("title", title);
    formData.append("content", content);
    image && formData.append("image", image);
    // formData.append("roomSize", roomSize);
    // formData.append("budget", budget);
    // formData.append("hasFurnitureTag", hasFurnitureTag);
    try {
      const res = await axios.post("/api/interior", formData);
      alert("게시글이 등록됐습니다.")
      navigation("/interior");
      console.dir(res);  
    } catch (error) {
      console.dir(error);
    }
    
  } 
  useEffect(() => {
  }, [])

  if (user === undefined){
    return (<>불러오는중</>)
  } else if (user === null){
    return <Navigate to={"/login"}></Navigate>
  }
  return (
    <div className={styles.container}>
      <Heading 
      engTitle={"ROOM JOURNAL"} 
      subTitle={"인테리어 글쓰기"} 
      description={"공간에 담긴 취향과 이야기를 Roomfit에 공유해 보세요."}
      />
      <form action="" className={styles.formBox} onSubmit={(e) => createPosts(e)}>
        <div>
          <label htmlFor="title">
            게시글 제목
          </label>
          <input 
            type="text" 
            className={styles.interiorInput} 
            placeholder="제목을 입력해주세요"
            value={title}
            onChange={(e) => setTitle(e.target.value)}
            required
          />
        </div>
        <div>
          <label htmlFor="interior-style">
            인테리어 스타일
          </label>
          <select  
            id="interior-style" 
            value={interiorStyle}
            onChange={(e) => {
              setInteriorStyle(e.target.value)
              console.log(e.target.value)
            }}
            required
          >
            <option value="MINIMAL">미니멀</option>
            <option value="SCANDINAVIAN">북유럽</option>
            <option value="MODERN">모던</option>
            <option value="INDUSTRIAL">인더스트리얼</option>
            <option value="CLASSIC">클래식</option>
            <option value="BOHEMIAN">보헤미안</option>
            <option value="JAPANDI">재팬디</option>
          </select>
        </div>
        <div>
          <label htmlFor="content">
            내용 작성
          </label>
          <textarea 
            name="" 
            id="content" 
            placeholder="공간을 꾸미며 발견한 나만의 팁이나 이야기를 남겨보세요"
            value={content}
            onChange={(e) => setContent(e.target.value)}
            required
          ></textarea>
        </div>
        <div>
          <label htmlFor="file">
            이미지 업로드
          </label>
          <input type="file" id="file" onChange={(e) => setImage(e.target.files[0])}/>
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