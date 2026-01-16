import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.jsx'
import ViewAllTickets from './ViewAllTickets.jsx'
import ViewTicketByID from './ViewTicketByID.jsx'
import AddTicket from './AddTicket.jsx'

createRoot(document.getElementById('root')).render(
  <StrictMode>
    {/* <App /> */}
  {/* <ViewAllTickets /> */}
  {/* <ViewTicketByID /> */}
  <AddTicket />
  </StrictMode>,
)
