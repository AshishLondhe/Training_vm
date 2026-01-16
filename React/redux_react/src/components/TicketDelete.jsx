import { useDispatch } from "react-redux";
import { deleteTicket } from "../features/tickets/ticketsSlice";

export default function TicketDelete({ id }) {
  const dispatch = useDispatch();

  return (
    <button
      style={{ marginLeft: "10px", background: "red", color: "white" }}
      onClick={() => dispatch(deleteTicket(id))}
    >
      Delete
    </button>
  );
}
