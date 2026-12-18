import { Route, Routes } from 'react-router-dom'
import LoginPage from './pages/LoginPage'
import RegisterPage from './pages/RegisterPage'
import FindIdPage from './pages/FindIdPage'

function App() {
  return (
    // 콘텐츠가 중간에 오도록
    <div className='container'>  
      <Routes>
        <Route path='/login' element={<LoginPage/>}/>
        <Route path='/register' element={<RegisterPage/>}/>
        <Route path='/find-id' element={<FindIdPage/>}/>
      </Routes>
    </div>
    
  )
}

export default App