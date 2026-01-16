import { useState } from "react";
import { useDispatch } from "react-redux";
import { addTicket } from "../features/tickets/ticketsSlice";

export default function TicketAdd() {
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");

  const dispatch = useDispatch();

  const handleSubmit = (e) => {
    e.preventDefault();

    dispatch(addTicket({ title, description }));

    setTitle("");
    setDescription("");
  };

  return (
    <div style={{ marginBottom: "20px" }}>
      <h2>➕ Add Ticket</h2>

      <form onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder="Ticket title"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          required
        /><br /><br />

        <textarea
          placeholder="Ticket description"
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          required
        /><br /><br />

        <button type="submit">Add Ticket</button>
      </form>
    </div>
  );
}
