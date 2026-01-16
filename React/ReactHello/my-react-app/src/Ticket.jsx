

//Ticket.js
// export default function Ticket(props){  
//      return(
//         <div>
//             {props.tickets.map(ticket=>
//                 <div key={ticket.id}>
//                     <h3>{ticket.id}</h3>
//                     <h3>{ticket.title}</h3> 
//                     <h3>{ticket.date.toDateString()}</h3>
//                 </div>  
//             )}
//         </div>
//      );
// }


//Ticket.js
// import { Component } from "react";

// export default class Ticket extends Component{  
//     render(){
//         const { tickets } = this.props;
//         return(
//             <div>
//                 {tickets.map(ticket=>
//                     <div key={ticket.id}>
//                         <h3>{ticket.id}</h3>
//                         <h3>{ticket.title}</h3> 
//                     <h3>{ticket.date.toDateString()}</h3>
//                 </div>  
//             )}
//         </div>
//      );
//     }
// }

// import { useState } from "react";

// export default function Ticket(props) {
//   const [ticket, setTicket] = useState(props.ticket);

//   return (
//     <div>
//       <h2>{ticket.id}</h2>
//       <h2>{ticket.title}</h2>
//       <h3>{ticket.date.toDateString()}</h3>
//       <h3>{ticket.status}</h3>

//       <button
//         onClick={() =>
//           setTicket({
//             ...ticket,
//             status: "closed",
//             date: new Date()
//           })
//         }
//       >
//         Click here
//       </button>
//     </div>
//   );
// }


//Ticket.js
// import React, {Component} from 'react';
// export default class Ticket extends Component{
//     constructor(props){
//         super(props);
//         this.state = {ticket: this.props.ticket};
//     }

//     render(){
//         return(
//             <div>
//                     <div>
//                         <h3>{this.state.ticket.id}</h3>
//                         <h3>{this.state.ticket.title}</h3>
//                         <p>{this.state.ticket.date.toDateString()}</p>
//                         <p>{this.state.ticket.status}</p>
//                     </div>
//                 <button onClick={() =>this.setState({ticket: this.state.ticket.status === "open"? { ...this.state.ticket, status: "closed", date: new Date() }: this.state.ticket})}>
//                     Resolve ticket
//                 </button>
//             </div>
//         );
//     }               
// }


//Ticket.js
import React, {Component} from 'react';
export default class Ticket extends Component{
    constructor(props){
        super(props);
        this.state = {ticket: this.props.ticket};
    }

    render(){
        return(
            <div>
                    <div>
                        <h3>{this.state.ticket.id}</h3>
                        <h3>{this.state.ticket.title}</h3>
                        <p>{this.state.ticket.date.toDateString()}</p>
                        <p>{this.state.ticket.status}</p>
                    </div>
                <button onClick={() =>this.setState({ticket: this.state.ticket.status === "open"? { ...this.state.ticket, status: "closed", date: new Date() }: this.state.ticket})}>
                    Resolve ticket
                </button>
            </div>
        );
    }               
}
