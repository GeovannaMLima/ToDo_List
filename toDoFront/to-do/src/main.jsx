import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import ToDo from './page/toDo'
import { BrowserRouter, Routes, Route } from 'react-router-dom'

createRoot(document.getElementById('root')).render(
  <StrictMode>
    <BrowserRouter>
      <Routes>
        <Route path='/' element={<ToDo />} />
      </Routes>
    </BrowserRouter>
  </StrictMode>,
)
