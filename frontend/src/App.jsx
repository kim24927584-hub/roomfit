import { Route, Routes } from 'react-router-dom'
import LoginPage from './pages/LoginPage'
import RegisterPage from './pages/RegisterPage'
import FindIdPage from './pages/FindIdPage'
import ChangePwPage from './pages/ChangePwPage'
import MyPage from './pages/MyPage'

function App() {
  return (
    // 콘텐츠가 중간에 오도록
    <div className='container'>  
      <Routes>
        <Route path='/login' element={<LoginPage/>}/>
        <Route path='/register' element={<RegisterPage/>}/>
        <Route path='/find-id' element={<FindIdPage/>}/>
        <Route path='/change-pw' element={<ChangePwPage/>}/>
        <Route path='/mypage' element={<MyPage/>}/>
      </Routes>
    </div>
    
  )
}

export default App