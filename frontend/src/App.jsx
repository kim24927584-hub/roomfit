import { Route, Routes } from 'react-router-dom'
import LoginPage from './pages/LoginPage/LoginPage'
import RegisterPage from './pages/RegisterPage/RegisterPage'
import FindIdPage from './pages/FindIdPage/FindIdPage'
import ChangePwPage from './pages/ChangePwPage/ChangePwPage'
import MyPage from './pages/MyPage/MyPage'
import Layout from './components/layout/Layout'
import HomePage from './pages/HomePage/HomePage'
import MemberEditPage from './pages/MemberEditPage/MemberEditPage'
import ProfilePage from './pages/ProfilePage/ProfilePage'
import InteriorWritePage from './pages/InteriorWritePage/InteriorWritePage'
import InteriorListPage from './pages/InteriorListPage/InteriorListPage'
import ShopListPage from './pages/ShopListPage/ShopListPage'
import CommunityPage from './pages/CommunityPage/CommunityPage'
import CommunityDetailPage from './pages/CommunityDetailPage/CommunityDetailPage'
import CommunityWritePage from './pages/CommunityWritePage/CommunityWritePage'
import InteriorDetailPage from './pages/InteriorDetailPage/InteriorDetailPage'
import RecommendPage from './pages/Recommend/RecommendPage'
import ShopDetailPage from './pages/ShopDetailPage/ShopDetailPage'
import CartPage from './pages/CartPage/CartPage'

function App() {
  return (
    <Layout>
      <Routes>
        <Route path='/' element={<HomePage/>}/>
        <Route path='/login' element={<LoginPage/>}/>
        <Route path='/register' element={<RegisterPage/>}/>
        <Route path='/find-id' element={<FindIdPage/>}/>
        <Route path='/change-pw' element={<ChangePwPage/>}/>
        <Route path='/mypage' element={<MyPage/>}/>
        <Route path='/member/edit' element={<MemberEditPage/>}/>
        <Route path='/profile' element={<ProfilePage/>}/>
        <Route path='/interior' element={<InteriorListPage/>}/>
        <Route path='/interior/write' element={<InteriorWritePage/>}/>
        <Route path='/interior/detail' element={<InteriorDetailPage/>}/>
        <Route path='/community' element={<CommunityPage/>}/>
        <Route path='/shop' element={<ShopListPage/>}/>
        <Route path='/community/detail' element={<CommunityDetailPage/>}/>
        <Route path='/community/write' element={<CommunityWritePage/>}/>
        <Route path='/recommend' element={<RecommendPage/>}/>
        <Route path='/shop/detail' element={<ShopDetailPage/>}/>
        <Route path='/cart' element={<CartPage/>}/>
      </Routes>
    </Layout>
  )
}

export default App