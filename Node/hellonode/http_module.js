// var http=require('http');
// var server=http.createServer(function(req,res){
//     res.writeHead(200,{'Content-Type':'text/plain'});
//     res.write('Hello World\n');
//     res.end();
// }).listen(8787);
// console.log('Server running at http://8787');

// var http=require('http');
// var readline=require('readline-sync');

// http.createServer(function(req,res){
//     res.writeHead(200,{'Content-Type':'text/html'});
//     var promptInput=readline.prompt("enter your name: ");
//     res.write(`Hello ${promptInput}\n`);
//     res.end();
// }).listen(8998);
// console.log('Server running at http://8998');


const http = require('http');
http.createServer((req, res) => {
  if (req.url === '/') {
    res.end("Home Page");
  }
  else if (req.url === '/about') {
    res.end("About Page");
  }
  else if (req.url === '/contact') {
    res.end("Contact Page");
  }
  else {
    res.end("Page Not Found");
  }
}).listen(9090);