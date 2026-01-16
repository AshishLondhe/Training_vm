import { useSelector, useDispatch } from "react-redux";
import { resolveTicket, deleteTicket } from "../features/tickets/ticketsSlice";

export default function TicketList() {
  const tickets = useSelector(state => state.tickets);
  const dispatch = useDispatch();

  return (
    <div>
      <h2>🎫 Ticket List</h2>

      {tickets.map(ticket => (
        <div key={ticket.id} style={{ border: "1px solid gray", margin: "10px", padding: "10px" }}>
          <h3>{ticket.title}</h3>
          <p>{ticket.description}</p>
          <p>Created: {ticket.createdAt}</p>
          <p>Status: <b>{ticket.status}</b></p>

          {ticket.status === "open" && (
            <button onClick={() => dispatch(resolveTicket(ticket.id))}>
              Resolve
            </button>
          )}

          <button
            style={{ marginLeft: "10px", background: "red", color: "white" }}
            onClick={() => dispatch(deleteTicket(ticket.id))}
          >
            Delete
          </button>
        </div>
      ))}
    </div>
  );
}
