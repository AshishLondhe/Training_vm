import React from 'react';

var tickets=[
  {id:1, name:"John Doe", age:28, email:"john.doe@example.com"}]

const ShowDetails = ({ ...details }) => {
  return (
    <div>
      <h2>Details</h2>
      <p>Name: {details.name}</p>
      <p>Age: {details.age}</p>
      <p>Email: {details.email}</p>
    </div>
  );
};


ShowDetails(tickets);

export default ShowDetails;