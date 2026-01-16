const express = require('express')
const multer = require('multer')
//const path = require('path')
const app = express()
const PORT=3000
 
const storage = multer.diskStorage({
  destination: (req, file, callback) => {
    callback(null, 'uploads/');
  },
  filename: (req, file, callback) => {
    //callback(null, path.extname(file.originalname)+"-"+new Date().toDateString());
    callback(null, file.originalname+"-"+new Date().toDateString());
  }
});
 
const upload = multer({ storage });
 
app.post('/upload', upload.single('file'), (req, res) => {
  res.send('File uploaded successfully');
});
 
app.listen(PORT, () => {
  console.log(`Server running at http://localhost:${PORT}`);
});