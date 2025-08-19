# Employee Leave Management System (ELMS)

A **Spring Boot backend application** for managing employee leave requests with secure, role-based access.  
This system enables employees to apply for leave and administrators to review, approve, or reject requests efficiently.

---

## 🚀 Features
- **User Authentication & Authorization** with Spring Security + JWT
- **Role-based access control** (Admin / Employee)
- **Leave Management APIs**: Apply, Approve, Reject, View Status
- **Entity Relationships** with JPA (Employee ↔ Leave Request)
- **Email Notifications** via JavaMailSender for leave updates
- **Database Integration** with MySQL (using Spring Data JPA)
- **Layered Architecture** (Controller → Service → Repository)

---

## 🛠️ Tech Stack
- **Backend**: Java, Spring Boot, Spring Security, Spring Data JPA, JWT  
- **Database**: MySQL  
- **Build Tool**: Maven  
- **Other Tools**: Postman (API testing), Git, GitHub, IntelliJ IDEA / Eclipse  

---

## 📂 Project Structure


src/main/java/com/leavemanagement
│── config/ # Security & data seed configuration
│── controller/ # REST Controllers (Admin, Employee)
│── dto/ # Data Transfer Objects
│── entity/ # Entities (Employee, LeaveRequest, Role, etc.)
│── repository/ # Spring Data JPA Repositories
│── service/ # Business logic & services
│── ElmApplication.java # Main entry point




---

## ⚙️ Setup & Run
1. Clone the repository:
   ```bash
   git clone https://github.com/PremTan/Employee-Leave-Management-System.git

Navigate into the project:

cd Employee-Leave-Management-System


Configure MySQL Database in application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/elmdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


Run the project:

mvn spring-boot:run

🔑 API Endpoints
Authentication

POST /api/auth/login → Login & get JWT

POST /api/auth/register → Register new employee

Leave Management

POST /api/leaves/apply → Apply for leave (Employee)

GET /api/leaves → View leave requests (Employee/Admin)

PUT /api/leaves/{id}/approve → Approve leave (Admin)

PUT /api/leaves/{id}/reject → Reject leave (Admin)

🏆 Achievements

Implemented role-based authentication with JWT.

Integrated JavaMailSender to notify employees about leave approvals/rejections.

Optimized leave request workflow, reducing manual tracking efforts.

👨‍💻 Author

Prem Tandalekar
