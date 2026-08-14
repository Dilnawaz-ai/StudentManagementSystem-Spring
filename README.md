# 🎓 Student Management System

A backend REST API application built using **Java and Spring Boot** for managing student records.

---

## 📌 Project Overview

The **Student Management System** is a backend application that provides REST APIs for performing student management operations.

The application allows users to create, view, update, and delete student records through RESTful APIs.

The project follows a layered architecture using **Controller, Service, Repository, Entity, DTO, and Exception Handling** layers.

---

## 🚀 Features

- ✅ Add a new student
- ✅ Get all students
- ✅ Get student by ID
- ✅ Update student details
- ✅ Delete a student
- ✅ Search students
- ✅ Input validation
- ✅ Custom exception handling
- ✅ Pagination and sorting
- ✅ MySQL database integration
- ✅ RESTful API architecture
- ✅ API testing using Postman

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| **Java** | Backend programming |
| **Spring Boot** | Application development |
| **Spring Web** | REST API development |
| **Spring Data JPA** | Database operations |
| **Hibernate** | ORM |
| **MySQL** | Database |
| **Maven** | Project and dependency management |
| **Postman** | API testing |
| **Git & GitHub** | Version control |

---

## 🏗️ Project Structure

```text
StudentManagementSystem-Spring/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com.dilnawaz.studentmanagementsystem/
│       │       ├── controller/
│       │       │   └── StudentController.java
│       │       │
│       │       ├── service/
│       │       │   └── StudentService.java
│       │       │
│       │       ├── repository/
│       │       │   └── StudentRepository.java
│       │       │
│       │       ├── entity/
│       │       │   └── Student.java
│       │       │
│       │       ├── dto/
│       │       │   ├── StudentResponse.java
│       │       │   └── ApiResponse.java
│       │       │
│       │       └── exception/
│       │           └── StudentNotFoundException.java
│       │
│       └── resources/
│           └── application.properties
│
├── postman/
├── .gitignore
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

---

## 🔄 Application Architecture

```text
┌─────────────────────┐
│    Postman / Client │
└──────────┬──────────┘
           │
           ▼
┌─────────────────────┐
│  StudentController  │
└──────────┬──────────┘
           │
           ▼
┌─────────────────────┐
│    StudentService   │
└──────────┬──────────┘
           │
           ▼
┌─────────────────────┐
│  StudentRepository  │
└──────────┬──────────┘
           │
           ▼
┌─────────────────────┐
│    MySQL Database   │
└─────────────────────┘
```

### Architecture Flow

**Client → Controller → Service → Repository → Database**

* **Controller:** Handles HTTP requests and API endpoints.
* **Service:** Contains the application's business logic.
* **Repository:** Communicates with the database using Spring Data JPA.
* **Entity:** Represents the student table in the database.
* **DTO:** Used for transferring data between layers/API responses.
* **Exception:** Handles application-specific errors.

---

## 🔗 API Endpoints

| Method     | Endpoint                                   | Description            |
| ---------- | ------------------------------------------ | ---------------------- |
| **POST**   | `/students`                                | Add a new student      |
| **GET**    | `/students`                                | Get all students       |
| **GET**    | `/students/{id}`                           | Get student by ID      |
| **PUT**    | `/students/{id}`                           | Update student         |
| **DELETE** | `/students/{id}`                           | Delete student         |
| **GET**    | `/students/search?name={name}`             | Search students        |
| **GET**    | `/students/page?page=0&size=5&sortBy=name` | Pagination and sorting |

---

## 📥 API Request Examples

### 1. Add Student

**POST**

```text
http://localhost:8080/students
```

Request Body:

```json
{
    "id": 101,
    "name": "Dilnawaz",
    "email": "dilnawaz@gmail.com",
    "course": "B.Tech"
}
```

---

### 2. Get All Students

**GET**

```text
http://localhost:8080/students
```

---

### 3. Get Student by ID

**GET**

```text
http://localhost:8080/students/101
```

---

### 4. Update Student

**PUT**

```text
http://localhost:8080/students/101
```

Request Body:

```json
{
    "name": "Dilnawaz Updated",
    "email": "updated@gmail.com",
    "course": "M.Tech"
}
```

---

### 5. Delete Student

**DELETE**

```text
http://localhost:8080/students/101
```

---

### 6. Search Student

**GET**

```text
http://localhost:8080/students/search?name=Dilnawaz
```

---

### 7. Pagination and Sorting

**GET**

```text
http://localhost:8080/students/page?page=0&size=5&sortBy=name
```

Where:

* `page=0` → First page
* `size=5` → 5 records per page
* `sortBy=name` → Sort by student name

---

## 🗄️ Database

The project uses **MySQL** as the database.

The `Student` entity represents the `students` table.

### Student Fields

| Field    | Description       |
| -------- | ----------------- |
| `id`     | Unique student ID |
| `name`   | Student name      |
| `email`  | Student email     |
| `course` | Student course    |

---

## ⚙️ How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/Dilnawaz-ai/StudentManagementSystem-Spring.git
```

### 2. Open the Project

Open the project in:

* IntelliJ IDEA
* Eclipse
* VS Code

### 3. Configure MySQL

Open:

```text
src/main/resources/application.properties
```

Configure your MySQL database:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `YOUR_PASSWORD` with your MySQL password.

### 4. Compile the Project

```bash
mvn compile
```

### 5. Run the Application

```bash
mvn spring-boot:run
```

The application will run on:

```text
http://localhost:8080
```

---

## 🧪 API Testing

The REST APIs were tested using **Postman**.

Example:

```text
GET http://localhost:8080/students
```

Postman can be used to test:

* GET requests
* POST requests
* PUT requests
* DELETE requests

---

## 📚 Learning Outcomes

Through this project, I learned and practiced:

* Java backend development
* Spring Boot
* REST API development
* CRUD operations
* Spring Data JPA
* Hibernate
* MySQL database integration
* Dependency Injection
* DTO implementation
* Exception handling
* Input validation
* Maven
* API testing using Postman
* Git and GitHub

---

## 🔮 Future Improvements

The project can be further improved by adding:

* 🌐 Frontend using React
* 🔐 Authentication and Authorization
* 👤 Role-based access control
* 📖 Swagger/OpenAPI documentation
* 🧪 Unit and Integration Testing
* 📊 Student dashboard
* 🔎 Advanced search and filtering

---

## 👨‍💻 Author

### **Md Dilnawaz Zaman**

B.Tech Computer Science Student

GitHub:
[https://github.com/Dilnawaz-ai](https://github.com/Dilnawaz-ai)

---

## ⭐ Project

If you find this project useful, consider giving the repository a ⭐ on GitHub.
