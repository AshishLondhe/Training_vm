import { useState } from "react";
import axios from "axios";

export default function GetTicketById() {
  const [id, setId] = useState("");
  const [ticket, setTicket] = useState(null);

  const fetchTicket = () => {
    axios.get(`http://localhost:9876/api/tickets/get/${id}`)
      .then(res => setTicket(res.data))
      .catch(err => alert("Ticket not found"));
  };

  return (
    <div>
      <h2>Get Ticket By ID</h2>

      <input
        type="number"
        placeholder="Enter Ticket ID"
        value={id}
        onChange={e => setId(e.target.value)}
      />
      <button onClick={fetchTicket}>Search</button>

      {ticket && (
        <div>
          <p><b>ID:</b> {ticket.id}</p>
          <p><b>Issue:</b> {ticket.issue}</p>
          <p><b>Raised On:</b> {ticket.raisedon}</p>
        </div>
      )}
    </div>
  );
}
