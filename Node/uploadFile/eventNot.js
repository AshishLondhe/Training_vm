// Create a custom event emitter
const emitter = new EventTarget();

// Listener for greet
emitter.addEventListener('greet', () => {
  document.getElementById('output').innerText = "Hello!";
});


// Emit greet when button is clicked
document.getElementById('myButton').addEventListener('click', () => {
  emitter.dispatchEvent(new Event('greet'));
});
