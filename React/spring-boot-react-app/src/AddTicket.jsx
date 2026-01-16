import { useState } from "react";
import axios from "axios";

export default function AddTicket() {
  const [issue, setIssue] = useState("");
  const [raisedon, setRaisedon] = useState("");

  const saveTicket = () => {
    axios.post("http://localhost:9876/api/tickets/post", {
      issue,
      raisedon
    })
    .then(res => {
      alert("Ticket saved successfully");
      console.log(res.data);
    })
    .catch(err => console.error("Error saving ticket:", err));
  };

  return (
    <div>
      <h2>Add Ticket</h2>

      <input
        type="text"
        placeholder="Issue"
        value={issue}
        onChange={e => setIssue(e.target.value)}
      />

      <input
        type="date"
        value={raisedon}
        onChange={e => setRaisedon(e.target.value)}
      />

      <button onClick={saveTicket}>Save</button>
    </div>
  );
}
