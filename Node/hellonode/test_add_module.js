const a=require('./add_module');

const result=a.add(5,7);
console.log(`The sum of 5 and 7 is: ${result}`);

const diff=a.subtract(10,4);
console.log(`The difference of 10 and 4 is: ${diff}`);

console.log(`The value of PI is: ${a.PI}`); 