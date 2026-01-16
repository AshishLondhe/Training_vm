const http = require('http');
const fs = require('fs');
http.createServer((req, res) => {
  if (req.url === '/') {
    fs.readFile('home.html', (err, data) => {
     if(err) {console.log(err); return}	
      res.writeHead(200, { 'Content-Type': 'text/html' });
      res.end(data);
    });
  }
  else if (req.url === '/about') {
    fs.readFile('about.html', (err, data) => {
      res.writeHead(200, { 'Content-Type': 'text/html' });
      res.end(data);
    });
  }
  else if (req.url === '/contact') {
    fs.readFile('contact.html', (err, data) => {
      res.writeHead(200, { 'Content-Type': 'text/html' });
      res.end(data);
    });
  }
  else {
    res.end("Page Not Found");
  }
}).listen(9090);


 