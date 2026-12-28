import axios from 'axios';
import { createContext, useContext, useEffect, useState } from 'react';
const AuthContext = createContext(null);

export function AuthProvider({children}){
  const [user, setUser] = useState();

  const refresh = async () => {
    const res = await axios.get("/api/auth/me");
    const next = res.data && typeof res.data === "object" ? res.data : null
    setUser(next);
  }
  const login = async (username, password) => {
    

    const params = new URLSearchParams();
    params.append("loginId", username);
    params.append("password", password);

    
    await axios.post("/api/auth/login", params);
  }
  const logout = async () => {
    await axios.post("/api/auth/logout");
    refresh()
  }
  useEffect(() => {
    refresh()
  }, [])

  return(
    <AuthContext.Provider value={{user, refresh, login, logout}}>
      {children}
    </AuthContext.Provider>
  )
}
export function useAuth(){
  return useContext(AuthContext);
}