var fs=require('fs');
// fs.open('mynewfile.txt','w',function(err,file){
//     if(err) throw err;
//     console.log('File created successfully.');
// });
// fs.writeFile('mynewfile.txt','Hello content!',function(err){
//     if(err) throw err;
//     console.log('File written successfully.');
// });


// fs.appendFile('mynewfile.txt','\nAppended content!',function(err){
//     if(err) throw err;
//     console.log('File appended successfully.');
// });


// fs.readFile('mynewfile.txt','utf8',function(err,data){
//     if(err) throw err;
//     console.log('File content:',data);
// });

  
// fs.stat('mynewfile.txt',function(err,stat){
//     if(err) throw err;
//     console.log(stat);
//     console.log('Is file?',stat.isFile());
// });


// var fs=require('fs')
// fs.readFile('mynewfile.txt','utf8',(error,data)=>{
//     console.log("file reading operation started")
//     if(error){
//         console.log(error.message)
//         return
//     }
//     console.log("file data is as follows.\n",data)
// })

// apply try catch block to handle errors

// try{
//     fs.readFile('mynewfile.txt','utf8',function(err,data){  
//         if(err) throw err;
//         console.log('File content:',data);
//     });
// }catch(err){
//     console.log(err.message);
// }
// var data = fs.readFileSync('mynewfile.txt', 'utf8');
// console.log('File content:', data);

// use FileWrite function to write data to a file
// function writeFile(filePath, data) {
//     fs.writeFile(filePath, data, function(err) {
//         if(err) throw err;
//         console.log('File written successfully.');
//     });
// }

// read content of csv file line by line
// function readCsvFile(filePath) {
//     fs.readFile(filePath, 'utf8', function(err, data) {
//         if(err) throw err;
//         var lines = data.split('\n');
//         lines.forEach(function(line) {
//             console.log(line);
//         });
//     });
// }

// so where to give csv file name in above function call
// readCsvFile('ipl_auction.csv');


// i want diaplay this csv file content in decraing order of price column
// function readCsvFile(filePath) {
//     fs.readFile(filePath, 'utf8', function(err, data) {
//         if(err) throw err;  
//         var lines = data.split('\n');
//         var jsonData = lines.map(function(line) {
//             var values = line.split(',');
//             return { name: values[0], price: parseFloat(values[1]) };
//         });
//         jsonData.sort(function(a, b) {
//             return b.price - a.price;
//         }); 
//         jsonData.forEach(function(item) {
//             console.log(item);
//         });
//     });
// }
// readCsvFile('ipl_auction.csv');


//Reading from the specific position
// var fs=require('fs')
// fs.open('mynewfile.txt','r',(error,fd)=>{
//     if(error){
//         console.log(error)
//         return
//     }
//  const buffer = Buffer.alloc(1000);
//  fs.read(fd, buffer, 10, 10, 0, (error, bytesRead, buffer) => {
//     if (error){
//         console.log(error.message)
//         return
//     }
//  console.log('Bytes read:', bytesRead);
//  console.log('Data:', buffer.toString());
//  fs.close(fd,()=>{})
// })})


//writing or appending at specified position
var fs=require('fs')
fs.open('myfile.txt','w',(error,fd)=>{
        if(error){
                console.log(error)
                return
        }
    //using buffer
    const buffer = Buffer.from('write at specific position');
    fs.write(fd, buffer, 10, Buffer.byteLength, 0, (error, bytesWrite, buffer) => {
    if (error){
        console.log(error.message)
        return
    }
console.log('Bytes written:', bytesWrite);
console.log('Data:', fs.readFileSync('myfile.txt','utf8'));
 
    fs.close(fd,()=>{})
})})














