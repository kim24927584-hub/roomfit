import Paging from "@/components/Paging/Paging"
import styles from "./CommunityPage.module.css"
import Heading from "@/components/Heading/Heading"
import { useNavigate } from "react-router-dom"

const posts = [
  { id: 1, isNotice: true, title: "Roomfit 커뮤니티 이용 안내", author: "Roomfit", views: 1842 },
  { id: 2, isNotice: true, title: "Roomfit 커뮤니티 이용 안내", author: "Roomfit", views: 1842 },
  { id: 3, number: 1, title: "안녕하세요", author: "아무개", views: 3 },
  { id: 4, number: 2, title: "반갑습니다.", author: "김영철", views: 5 },
  { id: 5, number: 3, title: "반갑습니다.", author: "김영철", views: 5 },
  { id: 6, number: 4, title: "반갑습니다.", author: "김영철", views: 5 },
  { id: 7, number: 5, title: "반갑습니다.", author: "김영철", views: 5 },
];

function CommunityPage() {
  const navigation = useNavigate();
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
        <button onClick={()=>navigation("/community/write")} className={`btnPrimary ${styles.writeBtn}`}>+ 글쓰기</button>
      </div>
      
      <div className={styles.listHeader}>
        <p className="meta">자유게시판 · 게시글 106개</p>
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
            {posts.map((post) => (
              <tr key={post.id} className={post.isNotice ? styles.announce : undefined}>
                <td>{post.isNotice ? "공지" : post.number}</td>
                <td onClick={()=>navigation("/community/detail")} className={styles.postTitle}>{post.title}</td>
                <td>{post.author}</td>
                <td>{post.views.toLocaleString()}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
      <Paging/>
    </div>
  )
}

export default CommunityPage