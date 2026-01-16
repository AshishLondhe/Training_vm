// //App.js
// import Ticket from "./Ticket";  

// export default function App(){
//     var tickets=[
//         {id:"t101", title:"React not working", date:new Date("December 15, 2025")},
//         {id:"t102", title:"Maven not working", date:new Date("December 15, 2025")}
//     ]
//     return (<Ticket tickets={tickets}/>);
// }


// import Ticket from "./Ticket";

// export default function App() {
//   const ticket = {
//     id: "t101",
//     title: "React not working",
//     date: new Date("December 15, 2025"),
//     status: "open"
//   };

//   return <Ticket ticket={ticket} />;
// }


// //conditional rendering using && operator
// export default function App(){
//     var tickets=[
//         {id:"t101", title:"React not working", date:new Date("December 15, 2025"), status:"open"},
//         {id:"t102", title:"Node.js error", date:new Date("December 16, 2025"), status:"open"},
//         {id:"t103", title:"Database connection issue", date:new Date("December 17, 2025"), status:"closed"}
//     ];

//     return(
//         <div>
//             {tickets.map(ticket=>ticket.status==="open" &&		
//                 <div key={ticket.id}>
//                     <h3>{ticket.title}</h3> 
//                     <h3>{ticket.date.toDateString()}</h3>
//                     <h3>{ticket.status}</h3>
//                 </div>
//             )}
//         </div>
//     )
// }

//conditional rendering using ?: conditional operator
export default function App(){
    var tickets=[
        {id:"t101", title:"React not working", date:new Date("December 15, 2025"), status:"open"},
        {id:"t102", title:"Node.js error", date:new Date("December 16, 2025"), status:"open"},
        {id:"t103", title:"Database connection issue", date:new Date("December 17, 2025"), status:"closed"}
    ];

    return(
        <div>
            {tickets.map(ticket=>ticket.status==="open"
            ?
                <div key={ticket.id}>
                    <h3>{ticket.title}</h3> 
                    <h3>{ticket.date.toDateString()}</h3>
                    <h3>{ticket.status}</h3>
                </div>
            :null
            )}
        </div>
    )
}