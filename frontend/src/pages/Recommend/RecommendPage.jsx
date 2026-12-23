import Heading from "@/components/Heading/Heading"
import styles from "./RecommendPage.module.css"

const recommendPosts = [
  { id: 1, score: 98, title: "햇살이 머무는 화이트 우드 거실", style: "북유럽" },
  { id: 2, score: 95, title: "블랙 포인트로 완성한 원룸 인테리어", style: "모던" },
  { id: 3, score: 92, title: "라탄과 식물로 채운 포근한 침실", style: "내추럴" },
  { id: 4, score: 89, title: "작은 방을 넓게 쓰는 가구 배치", style: "북유럽" },
  { id: 5, score: 86, title: "선을 정리한 깔끔한 홈오피스", style: "모던" },
  { id: 6, score: 83, title: "린넨 커튼과 원목으로 꾸민 다이닝룸", style: "내추럴" },
];

const recommendProducts = [
  { id: 1, name: "오크 원목 침대 프레임", price: 329000 },
  { id: 2, name: "미니멀 화이트 책상", price: 159000 },
  { id: 3, name: "4단 오픈 수납장", price: 89000 },
  { id: 4, name: "패브릭 1인 소파", price: 219000 },
  { id: 5, name: "라탄 펜던트 조명", price: 64000 },
  { id: 6, name: "린넨 암막 커튼", price: 45000 },
];

function RecommendPage() {
  return (
    <div className={styles.container}>
      <Heading
        engTitle={"RECOMMEND"}
        subTitle={"맞춤 추천"}
        description={"선호 스타일: 미니멀"}
      />
      <div className={styles.colorBox}>
        {["red", "blue", "green", "black"].map((color)=>(
          <div 
            key={color}
            style={{backgroundColor: color}} 
            className={styles.colorCircle}
          ></div>
        ))}
      </div>
      <p className={styles.advice}>침대·책상·수납 3종을 먼저 배치한뒤 소품을 추가하세요</p>
      <h1>추천 글</h1>
      <div className={styles.postList}>
        {recommendPosts.map((post) => (
          <div key={post.id} className={styles.postCard}>
            <span className={styles.score}>점수 {post.score}</span>
            <span className={styles.title}>{post.title}</span>
            <span className={styles.style}>{post.style}</span>
          </div>
        ))}
      </div>
      <h1>추천 상품</h1>
      <div className={styles.productList}>
        {recommendProducts.map((product) => (
          <div key={product.id} className={styles.productCard}>
            <span className={styles.productName}>{product.name}</span>
            <span className={styles.productPrice}>{product.price}원</span>
          </div>
        ))}
      </div>
    </div>
  )
}

export default RecommendPage