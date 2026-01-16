const EventEmitter = require('events');
const emitter = new EventEmitter();
 


// listener
emitter.on('greet', () => {
  console.log('Hello!');
});
 
emitter.on('add',(a,b)=>{console.log(a+b)})
 
// trigger event
emitter.emit('greet');
emitter.emit('add',10,20);


