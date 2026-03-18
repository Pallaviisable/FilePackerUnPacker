# 🔐 File Packer & Unpacker (Java)

A professional Java-based utility to pack multiple files into a single archive and unpack them back using a custom file format and XOR-based encryption. The project is designed using a modular multi-package architecture, following clean coding practices.

---

## 🚀 Features

✔️ Packs multiple files into a single archive file  
✔️ Unpacks files with original name and structure  
✔️ Custom 100-byte header for metadata (file name + size)  
✔️ XOR-based encryption & decryption mechanism  
✔️ Efficient buffer-based file handling  
✔️ Modular design using Java packages  
✔️ Console-based user interaction  

---

## 🛠️ Technologies Used

- Java  
- File Handling (FileInputStream, FileOutputStream)  
- Object-Oriented Programming (OOP)  
- Basic Cryptography (XOR Encryption)  



## 📂 Project Structure

```
FilePackerUnpacker/
│
├── MainApp/
│   └── Main.java
│
├── Packer/
│   └── FilePacker.java
│
├── Unpacker/
│   └── FileUnpacker.java

```

## ▶️ How to Run

Step 1: Compile
javac MainApp/*.java Packer/*.java Unpacker/*.java

Step 2: Run
java MainApp.Main

---

## 🧠 Working Principle

- Each file is stored with a fixed-size header (100 bytes)  
- Header contains:
  - File Name  
  - File Size  
- File data is encrypted using XOR operation (key = 0x11)  
- During unpacking:
  - Header is read first  
  - File metadata is extracted  
  - Data is decrypted  
  - Original files are reconstructed  

---

## 💡 Key Highlights

- Designed using multi-package architecture  
- Separation of concerns (Main, Packer, Unpacker)  
- Efficient handling of file streams  
- Real-world system design implementation  
- Clean and maintainable code structure  

---

## 🎯 Learning Outcomes

- Java file handling in depth  
- Working with binary data  
- Encryption & decryption basics  
- Modular programming & package design  
- Building real-world utility tools  

---

## 📌 Future Enhancements

- GUI interface (JavaFX / Swing)  
- Support for large files using chunk processing  
- Stronger encryption algorithms (AES)  
- Compression techniques (ZIP-like functionality)  

---

## 👩‍💻 Author

Pallavi Sable
