# 🚀 Spring Boot User Management REST API

This project is my **first hands-on implementation of a REST API using Spring Boot**.
It focuses on building a simple and clean backend for managing user data with CRUD operations.

---

## 📌 Features

* ✅ Create User
* ✅ Get All Users
* ✅ Get User by ID
* ✅ Update User
* ✅ Delete User
* ✅ Proper HTTP Status Codes
* ✅ JSON Request & Response Handling

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* Postman (for testing APIs)

---

## 📂 API Endpoints

| Method | Endpoint     | Description       |
| ------ | ------------ | ----------------- |
| POST   | /myuser      | Create a new user |
| GET    | /myuser      | Get all users     |
| GET    | /myuser/{id} | Get user by ID    |
| PUT    | /myuser/{id} | Update user       |
| DELETE | /myuser/{id} | Delete user       |

---

## 📥 Sample Request (POST)

```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "city": "New York",
  "password": "SecurePassword123!"
}
```

---

## 📤 Sample Response

```json
{
  "message": "User created successfully",
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "city": "New York"
  }
}
```

---

## 🎯 Learning Outcome

This project helped me understand:

* How REST APIs work
* Controller, Service, Repository layers
* Dependency Injection
* Handling HTTP requests and responses
* Working with databases using JPA

---

## 💡 Future Improvements

* 🔐 Add Spring Security (Authentication & Authorization)
* ✅ Input Validation
* 📄 Global Exception Handling
* 📊 Pagination & Sorting

---

## 🙌 Note

This is my **first REST API project**, and it represents my learning journey into backend development using Spring Boot.
I’m continuously improving and adding more features.

---

## 📬 Feedback

Any suggestions or improvements are welcome!
