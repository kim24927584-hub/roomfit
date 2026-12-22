import Paging from "@/components/common/paging/Paging"
import styles from "./CommunityPage.module.css"
import Heading from "@/components/Heading/Heading"
function CommunityPage() {
  return (
    <div className={styles.container}>
      <Heading
      engTitle={"ROOMFIT COMMUNITY"}
      subTitle={"커뮤니티"}
      description={"공간의 고민부터 일상의 발견까지, 함께 나눠요"}
      />
      <div className={styles.borderToolbar}>
        <div className={styles.tabMenu}>
          <button className="btnSecondary">자유게시판</button>
          <button className="btnSecondary">질문게시판</button>
          <button className="btnSecondary">후기게시판</button>
        </div>
        <button className={`btnPrimary ${styles.writeBtn}`}>+ 글쓰기</button>
      </div>
      
      <div className={styles.listHeader}>
        <p className={styles.meta}>자유게시판 · 게시글 106개</p>
        <select className={styles.orderOption}>
          <option value="">최신순</option>
          <option value="">조회순</option>
        </select>
      </div>
      <div className={styles.tableWrapper}>
        <table className={styles.postList}>
          <thead>
            <tr>
              <th>번호</th>
              <th>제목</th>
              <th>작성자</th>
              <th>조회수</th>
            </tr>
          </thead>
          <tbody>
            <tr  className={styles.announce}>
              <td>공지</td>
              <td>Roomfit 커뮤니티 이용 안내</td>
              <td>Roomfit</td>
              <td>1,842</td>
            </tr>
            <tr  className={styles.announce}>
              <td>공지</td>
              <td>Roomfit 커뮤니티 이용 안내</td>
              <td>Roomfit</td>
              <td>1,842</td>
            </tr>
            <tr>
              <td>1</td>
              <td>안녕하세요</td>
              <td>아무개</td>
              <td>3</td>
            </tr>
            <tr>
              <td>2</td>
              <td>반갑습니다.</td>
              <td>김영철</td>
              <td>5</td>
            </tr>
            <tr>
              <td>2</td>
              <td>반갑습니다.</td>
              <td>김영철</td>
              <td>5</td>
            </tr><tr>
              <td>2</td>
              <td>반갑습니다.</td>
              <td>김영철</td>
              <td>5</td>
            </tr><tr>
              <td>2</td>
              <td>반갑습니다.</td>
              <td>김영철</td>
              <td>5</td>
            </tr>
          </tbody>
        </table>
      </div>
      <Paging/>
    </div>
  )
}

export default CommunityPage