# 📚 Book Repository Backend

A powerful **Spring Boot backend application** for managing books with **JWT Authentication** and **MySQL database** integration.  
Built to handle user registration, login, and secure book management through RESTful APIs.

---

## 🚀 Features

- ✅ User Registration & Login using **JWT Authentication**
- 📘 CRUD Operations for Books (Create, Read, Update, Delete)
- 🧠 Built with **Spring Boot** and **Spring Security**
- 🗄️ MySQL Database Integration
- 🔒 Secure API Endpoints
- ⚙️ Postman Tested Endpoints

---

## 🛠️ Technologies Used

- **Java 17+**
- **Spring Boot**
- **Spring Security + JWT**
- **MySQL**
- **Maven**
- **Postman (for API Testing)**

---

## 📁 Project Structure

bookrepository/
├── src/main/java/com/bookrepo/bookrepository/
│ ├── Controller/
│ ├── Entity/
│ ├── Repository/
│ ├── Service/
│ ├── Config/
│ └── Util/
├── src/main/resources/
│ └── application.properties
├── pom.xml
└── README.md

---


---

## ⚡ API Endpoints

| Method | Endpoint | Description |
|--------|-----------|-------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login and get JWT token |
| GET | `/api/books` | Get all books |
| GET | `/api/books/{id}` | Get book by ID |
| POST | `/api/books` | Add new book |
| PUT | `/api/books/{id}` | Update book |
| DELETE | `/api/books/{id}` | Delete book |

---

## 🧩 Setup Instructions

1. Clone the repository  
   ```bash
   git clone https://github.com/Gouthaman-10/bookrepository.git
   cd bookrepository

---

👨‍💻 Developer

Gouthaman M
🎓 BE – Biomedical Engineering | 💻 Full Stack Java Developer
