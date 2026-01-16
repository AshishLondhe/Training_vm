//  var promise=new Promise((res,rej)=>{
//         if(2>1)
//             // res('success')
//             setTimeout(()=>res('success after timeout'),1000)
//         else
//             rej('failure')
//     });

//     promise
//         .then((msg)=>console.log('successful',msg))
//         .catch((err)=>console.log('rejected',err))   


//new

// class Ticket {
//     constructor(id, description) {
//         this.id = id;
//         this.description = description;
//     }

//     getTicketDetails() {
//         console.log(`ID: ${this.id}, Description: ${this.description}`);
//     }
// }

// class TicketDao {
//     raiseTicket(ticket) {
//         //console.log(`Raising Ticket: ${ticket.description}`);
//         ticket.getTicketDetails()
//         return new Promise((resolve, reject)=>{
//             setTimeout(() => {
//                 console.log(`Ticket raised at ${new Date()}`);
//                 resolve()
//             }, 1000)
//         });
//     }

//     resolveTicket(ticket) {
//         //console.log(`Resolving Ticket: ${ticket.description}`);
//         ticket.getTicketDetails()
//         return new Promise((resolve, reject)=>{
//         setTimeout(() => {
//             console.log(`Ticket resolved at ${new Date()}`);
//             //resolve()
//             reject()
//         }, 1000);
//         });
//     }

//     closeTicket(ticket) {
//         //console.log(`Closing Ticket: ${ticket.description}`);
//         ticket.getTicketDetails()
//         setTimeout(() => {
//             console.log(`Ticket closed at ${new Date()}`);
//         }, 1000);
//     }
// }
// let ticket = new Ticket(101, "Cannot login the system");
// let dao = new TicketDao();

// var promise=dao.raiseTicket(ticket)
// promise
//     .then(()=>dao.resolveTicket(ticket))
//     .then(()=>dao.closeTicket(ticket))
//     .catch(()=>{})



    //new


class PromiseDemo {
    greet(name) {
        return new Promise((resolve,reject) => {
            console.log(`Hello ${name}`);
            setTimeout(()=>resolve(),1000); // Resolve the promise after greeting
        });
    }

    treat() {
        return new Promise((resolve,reject) => {
            console.log("Please have tea or coffee");
            setTimeout(()=>resolve(),2000); 
        });
    }

    discuss() {
        return new Promise((resolve,reject) => {
            console.log("Please discuss project");
            setTimeout(()=>resolve(),5000); 
        });
    }

    close() {
        console.log("Let's end up the meet");
    }
}

const promiseDemo = new PromiseDemo();

var promise=promiseDemo.greet("Prasad")
promise
     .then(() => promiseDemo.treat())
     .then(() => promiseDemo.discuss())
     .then(() => promiseDemo.close());

     