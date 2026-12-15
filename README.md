# 🏨 Hostel Management System

### Java Full-Stack Web Application ###

A Java-based web application developed as part of my Web Application Development practical exercises.

This project demonstrates a basic user authentication system using **Java Servlets, JDBC, MySQL, HTML, and Apache Tomcat**.

This is my first Java Full-Stack project and an important milestone in my journey toward becoming a professional software developer.

---

## 🚀 Project Overview

The Hostel Management System implements a simple registration and login workflow.

Users can create an account, log in with their registered credentials, and access a welcome page after successful authentication.

The application connects its frontend to a MySQL database through Java Servlets and JDBC.

## ✨ Features

- **User Registration:** Register with username, email, and password.
- **Duplicate Username Validation:** Prevents registering an existing username.
- **User Login:** Verifies registered user credentials.
- **Session Management:** Maintains user login sessions using `HttpSession`.
- **Welcome Dashboard:** Displays a welcome message and registered user information.
- **Logout:** Invalidates the active session.
- **Database Integration:** Stores and retrieves user information using MySQL.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| HTML5 | Frontend structure |
| Java | Application logic |
| Java Servlets | Request and response handling |
| JDBC | Database connectivity |
| MySQL 8.0 | Database management |
| Apache Tomcat 9 | Application server |
| Eclipse IDE | Development environment |

## 📂 Project Structure

```text
Hostel_Management_System/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── in/kce/wad/
│       │       ├── dao/
│       │       │   └── UserDAO.java
│       │       │
│       │       ├── model/
│       │       │   └── User.java
│       │       │
│       │       ├── servlet/
│       │       │   ├── LoginServlet.java
│       │       │   ├── SignupServlet.java
│       │       │   └── WelcomeServlet.java
│       │       │
│       │       └── util/
│       │           └── DBUtil.java
│       │
│       └── webapp/
│           ├── index.html
│           ├── signup.html
│           ├── login.html
│           │
│           └── WEB-INF/
│               └── lib/
│                   └── mysql-connector-j.jar
│
├── README.md
└── .gitignore
```

## 🗄️ Database Configuration

**Database Name:** `hostel_db`

**Table Name:** `hostel_users`

### Database Table

| Column | Data Type | Description |
|---|---|---|
| id | INT | Primary key, auto increment |
| username | VARCHAR(50) | Unique username |
| password | VARCHAR(255) | User password |
| email | VARCHAR(100) | User email |
| created_at | TIMESTAMP | Account creation time |

### SQL Setup

Create the database and table using the following SQL commands:

```sql
CREATE DATABASE hostel_db;

USE hostel_db;

CREATE TABLE hostel_users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

Verify the table:

```sql
DESC hostel_users;

SELECT * FROM hostel_users;
```

## ⚙️ Installation and Setup

### Prerequisites

Install the following software:

- Java JDK
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 9
- MySQL Server 8.0
- MySQL Connector/J


## 🔄 Application Workflow

```text
        User
         |
         v
    Registration
         |
         v
    SignupServlet
         |
         v
      UserDAO
         |
         v
    MySQL Database
         |
         v
      Login Page
         |
         v
     LoginServlet
         |
         v
    Credential Check
         |
     +---+---+
     |       |
   Valid   Invalid
     |       |
     v       v
  Welcome   Error
  Dashboard Message
     |
     v
    Logout
     |
     v
 Session Invalidated
```

## 👨‍💻 Developer

**Prakash S**

Information Technology Student | Aspiring Full-Stack Developer

This project is the beginning of my Java Full-Stack development journey. I believe in learning by building, improving through practice, and developing real-world applications step by step.

**Learning. Building. Improving.**

---

⭐ Thank you for visiting my project!

### Technologies
`Java` `Servlets` `JDBC` `MySQL` `HTML` `Apache Tomcat` `Eclipse` `Git` `GitHub`

#Java #FullStackDevelopment #JavaServlets #JDBC #MySQL #WebDevelopment #LearningByBuilding
