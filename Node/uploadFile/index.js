const express = require('express');
const multer = require('multer');
const fs = require('fs');
const app = express();
const PORT = 3000;

// Multer storage
const storage = multer.diskStorage({
  destination: (req, file, callback) => {
    callback(null, 'uploads/');
  },
  filename: (req, file, callback) => {
    callback(null, file.originalname + "-" + new Date().toDateString());
  }
});

const upload = multer({ storage });

// Serve client.html using fs.readFile
app.get('/', (req, res) => {
  fs.readFile('client.html', 'utf8', (err, html) => {
    if (err) {
      res.status(500).send('Error loading HTML file');
      return;
    }
    res.send(html);
  });
});

// Upload route
app.post('/upload', upload.single('file'), (req, res) => {
  res.send('File uploaded successfully');
});

// Start server
app.listen(PORT, () => {
  console.log(`Server running at http://localhost:${PORT}`);
});
