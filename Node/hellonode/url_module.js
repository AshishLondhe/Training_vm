// const my_url = require('url');

// const url_string = 'http://www.example.com:8080/pathname/?search=test#hash';    
// const parsed_url = my_url.parse(url_string);
// console.log('Host:', parsed_url.host);
// console.log('Pathname:', parsed_url.pathname);
// console.log('Search:', parsed_url.search);
// console.log('Hash:', parsed_url.hash);
// console.log('Protocol:', parsed_url.protocol);  
// console.log('Port:', parsed_url.port);
// console.log('Hostname:', parsed_url.hostname);
// console.log('Href:', parsed_url.href);
// console.log('Path:', parsed_url.path);
// console.log('Query:', parsed_url.query);
// console.log('Auth:', parsed_url.auth);

// const formatted_url = my_url.format(parsed_url);
// console.log('Formatted URL:', formatted_url);   
// const resolved_url = my_url.resolve('http://www.example.com/', '/newpath');
// console.log('Resolved URL:', resolved_url);



let myurl=new URL("http://localhost:5656/users?id=1&name=Ashish&id=2&name=Robert")
//console.log(URL.parse(myurl))
//console.log(URL.parse("http://www.google.com"))
console.log(myurl.pathname);
console.log(myurl.searchParams.get("id"));
console.log(myurl.searchParams.get("name"));
console.log(myurl.searchParams.get("city"));
console.log(myurl.searchParams.getAll("id"));
console.log(myurl.searchParams.append("salary","1.2"));
console.log(URL.parse(myurl));
console.log(myurl.searchParams.delete("id","2"));