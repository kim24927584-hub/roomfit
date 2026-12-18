import React from 'react'
import { Route, Routes } from 'react-router-dom'
import LoginPage from './pages/LoginPage'

function App() {
  return (
    // 콘텐츠가 중간에 오도록
    <div className='container'>  
      <Routes>
        <Route path='/login' element={<LoginPage/>}/>
      </Routes>
    </div>
    
  )
}

export default App