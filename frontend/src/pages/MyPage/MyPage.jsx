import { useAuth } from "@/auth";
import styles from "./MyPage.module.css"
import profileImg from "@/assets/프로필.jpg"
import { Navigate, useNavigate } from "react-router-dom";
import axios from "axios";
import { useEffect, useState } from "react";
function MyPage() {
  const {user, refresh} = useAuth();
  const navigate = useNavigate();
  // 유저, 취향 정보
  const [nickname, setNickname] = useState("");
  const [phone, setPhone] = useState("");
  const [gender, setGender] = useState("");
  const [roomSize, setRoomSize] = useState("");
  const [preferredStyle, setPreferredStyle] = useState("");
  const [hasFurniture, setHasFurniture] = useState("");
  const [budget, setBudget] = useState("");
  const [lifestyle, setLifestyle] = useState("");

  const [errorMessage, setErrorMessage] = useState("");
  const initProfile = async () => {
    try{
      const res = await axios.get("/api/member/profile");
      const result = res.data;
      if(result){
      setRoomSize(result.roomSize);
      setPreferredStyle(result.preferredStyle);
      setHasFurniture(result.hasFurniture);
      setBudget(result.budget);
      setLifestyle(result.lifestyle);
      }
    } catch (error){
      console.log(error);
    }
  }
  const initUser = () => {
    if (user){
      setNickname(user.nickname)
      setPhone(user.phone)
      setGender(user.gender || "O")
    }
    
  }
  const editUser = async (e) => {
    e.preventDefault();
    try{
      const res = await axios.post("/api/member/edit", {
        nickname, phone, gender
      })
      alert(res.data.message);
      refresh();

    }catch (error){
      console.log(error)
    }
  }
  const editStyle = async (e) => {
    e.preventDefault();
    try{
      const res = await axios.post("/api/member/profile",{
        roomSize,budget, preferredStyle, lifestyle, hasFurniture
      })
      console.log(res);
      alert("취향 정보가 성공적으로 수정되었습니다.");

      const newStyle = res.data;
      setBudget(newStyle.budget);
      setRoomSize(newStyle.roomSize);
      setPreferredStyle(newStyle.preferredStyle);
      setLifestyle(newStyle.lifestyle);
      setHasFurniture(newStyle.hasFurniture);
    }catch (error) {
      alert(error.response.data.message);
    }
  }
  const reqWithDrawal = async () => {
    if(!user){
      return;
    }
    try{
      if(!confirm("정말 탈퇴하시겠습니까?")) return;
      await axios.post("/api/member/withdraw");
      refresh();
      navigate("/")
    } catch (error) {
      console.dir(error)
    }
    
  }
  useEffect( () => {
    initProfile();
  }, [])
  useEffect( () => {
    initUser();
    
  }, [user])

  if (user === undefined){
    return (<>불러오는중...</>)
  } else if(user === null){
    return <Navigate to="/login"/>
  }

  return (
    <div className={styles.container}>
      <div className={styles.topBorderBox}>
        <div className={styles.hBox}>
          <div className={styles.bgBox}>
            <div className={styles.topContent}>
              <img src={profileImg} alt="" />
              <span className={styles.topName}>
                {user && user.nickname}
              </span>
              <button 
              className={`btnSecondary ${styles.withDrawalBtn} ` }
              onClick={() => reqWithDrawal()}
              >탈퇴</button>
            </div>
          </div>
        </div>
      </div>
      {/* 상단 끝  */}
      {/* 하단 시작 */}
      <div className={styles.bottomBorderBox}>
        {/* 회원정보 */}
          <form 
          className={styles.userInfoBox}
          onSubmit={(e) => editUser(e)}
          >
            <div className={styles.header}>
              <h1 className={styles.infoTitle}>회원정보</h1>
              <button 
              className={`btnSecondary ${styles.infoEditBtn}`}
              >수정</button>
            </div>
            <div className={styles.infoBody}>
              <div className={styles.nickName}>
                <label htmlFor="nickname">닉네임</label>
                <input 
                type="text" 
                id="nickname" 
                value={nickname} 
                onChange={(e)=>setNickname(e.target.value)}
                required
                />
              </div>
              <div className={styles.phone}>
                <label htmlFor="phone">전화번호</label>
                <input 
                type="text" 
                id="phone" 
                value={phone}
                onChange={(e) => setPhone(e.target.value)}
                />
              </div>
              <div className={styles.gender}>
                <label htmlFor="gender">성별</label>
                <select 
                name="gender" 
                value={gender} 
                id="gender"
                onChange={(e) => setGender(e.target.value)}>
                    <option value="O">성별 선택</option>
                    <option value="M" >남</option>
                    <option value="F">여</option>
                </select>
              </div>
            </div>
          </form>
          {/* 취향 정보 */}
          <form className="tasteBox" onSubmit={(e) => editStyle(e)}>
            <div className={styles.header}>
              <h1 className={styles.infoTitle}>취향정보</h1>
              <button 
              className={`btnSecondary ${styles.infoEditBtn}`}
              >수정</button>
            </div>
            <div className={styles.infoBody}>
              <div className="space">
                <label htmlFor="space">평수<span className={styles.smallText}>m<sup>2</sup></span></label>
                <input 
                type="text" 
                id="space" 
                value={roomSize}
                onChange={(e) => {setRoomSize(e.target.value)}}
                required
                />
              </div>
              <div className="style">
                <label htmlFor="style">스타일</label>
                <input 
                type="text" 
                id="style" 
                value={preferredStyle}
                onChange={(e) => {setPreferredStyle(e.target.value)}}
                required
                />
              </div>
              <div className="furniture">
                <label htmlFor="furniture">가구</label>
                <select 
                value={hasFurniture} 
                onChange={(e) => {setHasFurniture(e.target.value)}}
                >
                  <option value="false">없음</option>
                  <option value="true">있음</option>
                </select>
              </div>
              <div className="budget">
                <label htmlFor="budget">예산<span className={styles.smallText}>만원</span></label>
                <input 
                type="text"
                id="budget" 
                value={budget}
                onChange={(e) => {setBudget(e.target.value)}}
                required
                />
              </div>
              <div className="life">
                <label htmlFor="life">생활</label>
                <input 
                type="text" 
                id="life" 
                value={lifestyle }
                onChange={(e) => {setLifestyle(e.target.value)}}
                />
              </div>
            </div>
          </form>
      </div>
    </div>
  )
}

export default MyPage