import axios from "axios";
import { useEffect, useState } from "react";

export default function ViewAllTickets() {
  const [tickets, setTickets] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:9876/api/tickets/get")
      .then(res => setTickets(res.data))
      .catch(err => console.error("Error fetching tickets:", err));
  }, []);

  return (
    <div>
      <h2>All Tickets</h2>

      {tickets.length === 0 && <p>No tickets found</p>}

      {tickets.map(ticket => (
        <div key={ticket.id} style={{ border: "1px solid #ccc", margin: "10px", padding: "10px" }}>
          <p><b>ID:</b> {ticket.id}</p>
          <p><b>Issue:</b> {ticket.issue}</p>
          <p><b>Raised On:</b> {ticket.raisedon}</p>
        </div>
      ))}
    </div>
  );
}
//useEffect 