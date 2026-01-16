import './App.css'
import TicketAdd from './components/TicketAdd.jsx'
import TicketDelete from './components/TicketDelete.jsx'
import TicketList from './components/TicketList.jsx'

function App() {
  

  return (
 
    <div>
      <h1>Ticket Resolution App</h1>
      <TicketList />
      <TicketAdd />
      {/* <TicketDelete  /> */}
    </div>
  )
}

export default App
