import { createSlice } from "@reduxjs/toolkit";

const initialState = [
  {
    id: "t101",
    title: "React not rendering",
    description: "JSX issue in component",
    status: "open",
    createdAt: "2023-10-01"
  },
  {
    id: "t102",
    title: "API error",
    description: "500 error from backend",
    status: "open",
    createdAt: "2023-10-01"
  }
];

const ticketsSlice = createSlice({
  name: "tickets",
  initialState,
  reducers: {
    addTicket: (state, action) => {
      state.push({
        id: crypto.randomUUID(),
        title: action.payload.title,
        description: action.payload.description,
        status: "open",
        createdAt: new Date().toISOString().split("T")[0]
      });
    },

    

    resolveTicket: (state, action) => {
      const ticket = state.find(t => t.id === action.payload);
      if (ticket) {
        ticket.status = "resolved";
        ticket.createdAt = new Date().toISOString().split("T")[0];
      }
    },
    
    deleteTicket: (state, action) => { return state.filter(t => t.id !== action.payload); }
  }
});

export const { addTicket, resolveTicket,deleteTicket } = ticketsSlice.actions;
export default ticketsSlice.reducer;
