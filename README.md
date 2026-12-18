# 팀 공통 규칙

> 4명 · 화면 2명 / API 2명
> 모르는 게 생기면 혼자 오래 붙잡지 말고 바로 팀 채팅에 물어보기. **git에서 이상한 메시지가 나오면 아무것도 누르지 말고 캡처해서 공유하기.**

---

## 1. 커밋은 기능 단위로

여러 작업을 한꺼번에 커밋하면 GitHub에서 무슨 작업을 했는지 알기 어렵다. 기능 하나가 끝나면 그 부분만 먼저 커밋한다.

### 필요한 파일만 골라서 add

```bash
git status                     # 바뀐 파일 목록 확인
git add src/main/java/.../LoginController.java   # 이번 기능에 해당하는 파일만
git commit -m "feat: 로그인 API 추가"
```

> IntelliJ 커밋 창(`Ctrl + K`)에서는 체크박스로 파일을 골라 커밋할 수 있다. 터미널보다 쉬우니 이걸 써도 된다.

### 커밋 메시지 규칙

`종류: 무엇을 했는지` 형식으로, 한글로 쓴다.

| 종류 | 언제 | 예시 |
| --- | --- | --- |
| `feat` | 새 기능 | `feat: 회원가입 화면 추가` |
| `fix` | 버그 수정 | `fix: 로그인 실패 시 메시지 안 나오는 문제 수정` |
| `style` | 화면 디자인(CSS)만 수정 | `style: 상품 카드 여백 조정` |
| `refactor` | 기능은 그대로, 코드만 정리 | `refactor: 댓글 조회 로직 서비스로 이동` |
| `docs` | 문서 수정 | `docs: README 실행 방법 추가` |
| `chore` | 설정, 라이브러리 추가 | `chore: axios 설치` |

❌ `수정`, `asdf`, `ㅇㅇ`, `최종`, `진짜최종`

## 2. 브랜치 규칙

```
main  ←  dev  ←  feature/기능이름
(완성본)  (작업 모으는 곳)  (각자 작업)
```

| 브랜치 | 용도 | 누가 합치나 | 예시 |
| --- | --- | --- | --- |
| `main` | 발표·배포할 수 있는 완성본 | dev가 안정됐을 때 팀이 같이 확인하고 합침 | |
| `dev` | 기능들을 모으는 곳 (**기본 브랜치**) | PR을 짝꿍이 확인하고 합침 | |
| `feature/기능이름` | 기능 하나 작업 | | `feature/login-api`, `feature/shop-page` |
| `fix/내용` | 버그 수정 | | `fix/cart-total` |

- 🔒 **`main`, `dev`는 GitHub에서 직접 push가 막혀 있다.** `git push origin dev`를 하면 거절된다. 반드시 `feature/...` 브랜치에서 작업하고 PR로 합친다.
- 브랜치는 항상 **`dev`에서** 만든다.
- PR은 **`dev`로** 보낸다. (`dev`가 기본 브랜치라서 GitHub에서 자동으로 dev가 선택된다. 그래도 `base: dev`인지 한 번 확인!)
- `dev` → `main`은 기능이 어느 정도 모이고 4명이 모두 실행해 본 뒤에 합친다. (예: 중간 발표 전, 주 1회)

### 매일 작업 순서

```bash
# 1. 작업 시작 전: dev를 최신으로
git switch dev
git pull origin dev

# 2. 내 작업 브랜치 만들기 (기능 하나당 하나, dev에서 출발)
git switch -c feature/login-api

# 3. 작업하면서 기능 단위로 커밋
git add 파일
git commit -m "feat: 로그인 API 추가"

# 4. 작업 끝나면 내 브랜치를 GitHub에 올리기
git push origin feature/login-api

# 5. GitHub에서 Pull Request(PR) 만들기 (base: dev ← compare: feature/login-api)
```

- 브랜치는 **작게, 짧게**. 2~3일 넘게 안 합치면 충돌이 커진다.
- PR이 합쳐지면 다시 1번(`git switch dev` → `git pull origin dev`)부터 시작한다.
- **작업 전에 지금 어느 브랜치인지 확인하는 습관**을 들인다. `git branch`에서 `*` 표시가 붙은 것이 지금 브랜치다. (IntelliJ는 오른쪽 아래, VS Code는 왼쪽 아래에 표시됨)

### 실수로 dev에서 작업했을 때

push하면 이런 메시지가 나오며 거절된다.

```
! [remote rejected] dev -> dev (protected branch hook declined)
```

당황하지 말고 아래처럼 하면 된다. 작업한 내용은 사라지지 않는다.

**아직 커밋 안 했을 때** → 새 브랜치로 옮기기만 하면 된다. 수정한 내용은 그대로 따라온다.

```bash
git switch -c feature/기능이름
```

**이미 dev에 커밋했을 때**

```bash
git switch -c feature/기능이름      # 1. 지금 커밋을 그대로 가진 새 브랜치 만들기
git push origin feature/기능이름    # 2. 새 브랜치를 올리고 PR 만들기
git switch dev                      # 3. dev로 돌아가서
git reset --hard origin/dev         # 4. 내 컴퓨터의 dev를 GitHub의 dev와 똑같이 되돌리기
```

> 4번은 내 컴퓨터 dev에 있던 커밋을 지우는 명령이다. **1~2번이 끝났는지 확인한 뒤에** 실행한다. 헷갈리면 팀 채팅에 먼저 물어보기.

## 3. API 명세서가 기준

화면 팀과 API 팀이 따로 작업하기 때문에, **노션 API 명세서가 둘 사이의 약속**이다.

- URL, 요청 필드, 응답 필드 이름은 **명세서에 적힌 그대로** 만든다.
- 바꿔야 할 일이 생기면 **명세서를 먼저 고치고**, 상대 팀에게 알린 다음 코드를 고친다.
- API가 아직 없으면 화면 팀은 명세서의 응답 예시를 가짜 데이터로 넣어두고 먼저 화면을 만든다.
- 필드 이름은 `camelCase`로 통일한다. (`userName` ⭕, `user_name` ❌)

## 4. CSS 규칙

부트스트랩 같은 CSS 라이브러리는 쓰지 않고, **공부를 위해 CSS를 직접 작성한다.**

> roomfit1 화면 코드를 참고할 때 주의: roomfit1은 부트스트랩을 썼기 때문에 `btn btn-primary`, `form-control`, `mb-3` 같은 클래스는 우리 프로젝트에서 **아무 효과가 없다.** 클래스 이름은 우리 CSS에 맞게 새로 정한다.

### 파일 구조

```
src/
├─ styles/
│  ├─ variables.css   ← 색, 글자 크기, 간격 (팀 공통 디자인 값)
│  ├─ reset.css       ← 브라우저 기본 여백 제거 등
│  └─ common.css      ← 여러 화면에서 같이 쓰는 부품 (버튼, 입력창, 카드, 알림, 배지, 표)
├─ components/
│  ├─ Layout.jsx
│  └─ Layout.module.css     ← 컴포넌트 전용 스타일
└─ pages/
   ├─ LoginPage.jsx
   └─ LoginPage.module.css  ← 그 화면 전용 스타일
```

- `styles/` 세 파일은 `main.jsx`에서 **한 번만** import 한다. 그러면 모든 화면에 적용된다.
- **화면(페이지)이나 컴포넌트마다 `.module.css` 파일을 하나씩 만든다.** 파일 이름은 JSX 파일 이름과 맞춘다.
- 두 군데 이상에서 똑같이 쓰는 모양이 생기면 `common.css`로 옮긴다. (옮기기 전에 채팅으로 알리기)

### CSS Modules 사용법

이름이 `.module.css`로 끝나는 파일은 **그 파일을 import 한 컴포넌트에서만** 적용된다. 다른 팀원이 같은 클래스 이름(`.title`)을 써도 서로 겹치지 않는다.

```css
/* LoginPage.module.css */
.wrapper {
  max-width: 400px;
  margin: 0 auto;
  padding: var(--space-lg);
}

.title {
  font-size: var(--font-size-xl);
  margin-bottom: var(--space-md);
}
```

```jsx
// LoginPage.jsx
import styles from './LoginPage.module.css'

export default function LoginPage() {
  return (
    <div className={styles.wrapper}>
      <h1 className={styles.title}>로그인</h1>
      {/* common.css 의 공통 클래스는 문자열 그대로 쓴다 */}
      <button className="btn btn-primary">로그인</button>
    </div>
  )
}
```

| 어디 클래스? | 쓰는 법 |
| --- | --- |
| 내 `.module.css` | `className={styles.title}` |
| `common.css` (공통) | `className="btn"` |
| 둘 다 | ``className={`btn ${styles.loginButton}`}`` |

### 공통 값은 변수로

```css
/* styles/variables.css */
:root {
  --color-primary: #3b6ef5;
  --color-text: #222;
  --color-muted: #888;
  --color-border: #ddd;
  --color-danger: #e5484d;

  --font-size-sm: 0.875rem;
  --font-size-md: 1rem;
  --font-size-xl: 1.5rem;

  --space-sm: 8px;
  --space-md: 16px;
  --space-lg: 24px;

  --radius: 8px;
}
```

- 색, 글자 크기, 간격은 **변수로만** 쓴다. `color: #3b6ef5` ❌ → `color: var(--color-primary)` ⭕
- 새 변수가 필요하면 `variables.css`에 추가하고 채팅으로 알린다.
- 위 값은 예시이고, 실제 값은 화면 팀이 정한다.

### 작업 순서

1. 화면 팀 한 명이 `variables.css`, `reset.css`, `common.css`(버튼·입력창·카드·알림)를 먼저 만들어 **PR로 합친다.**
2. 나머지는 그 다음에 각자 페이지 + `.module.css` 작업을 시작한다.
3. `styles/` 폴더 파일은 **같이 쓰는 파일**이므로 고치기 전에 채팅으로 알린다.

### 금지

- ❌ 인라인 스타일 `style={{ color: 'red' }}`
- ❌ `!important`
- ❌ 부트스트랩 따라 하는 유틸리티 클래스 (`mb-3`, `d-flex` 등) 만들기 → 페이지 CSS에 `margin`, `display: flex`, `gap`을 직접 쓰면서 익힌다.
- ❌ 다른 사람 `.module.css` 파일 수정

### 이름 규칙

- `.module.css` 안의 클래스: `camelCase` (`.postCard`, `.loginButton`) → `styles.postCard`로 쓰기 편하다.
- `common.css` 클래스: `kebab-case` (`.btn-primary`, `.form-input`)

## 5. 절대 하지 않을 것

- ❌ `git push --force` (팀원 작업이 지워질 수 있다)
- ❌ `main`, `dev`에서 직접 작업 (push는 GitHub에서 막혀 있음)
- ❌ `node_modules`, `build`, `.idea` 커밋
- ❌ 충돌이 났을 때 상대방 코드를 확인 없이 지우기 → 해당 팀원과 같이 해결
- ❌ 실행 안 되는 상태로 PR 올리기

