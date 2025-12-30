import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import { BrowserRouter, Route, Routes } from 'react-router-dom'
import Register from './components/Register'
import Dashboard from './components/Dashboard'
import UpdateEmployee from './components/UpdateEmployee'
function App() {
  const [count, setCount] = useState(0)

  return (
    <>
       <BrowserRouter>
       <Routes>
        <Route path="/" element={<Register/>}> </Route>
        <Route path="/dashboard" element={<Dashboard/>}></Route>
        <Route path="/update/:id"element={<UpdateEmployee/>}></Route>
        
       </Routes>
       </BrowserRouter>
    </>
  )
}

export default App
