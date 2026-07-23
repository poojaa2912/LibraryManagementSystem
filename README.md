# Library Management System

A simple console-based Library Management System developed using Java, JDBC, and MySQL.

## Features

- Add Book
- View Books
- Search Book
- Add Student
- View Students
- Issue Book
- Return Book
- View Issued Books
- Menu-driven system

## Technologies Used

- Java
- JDBC
- MySQL
- MySQL Connector/J
- VS Code

## Project Structure

```text
LibraryManagementSystem/
│
├── src/
│   ├── Book.java
│   ├── BookDAO.java
│   ├── DBConnection.java
│   ├── IssueDAO.java
│   ├── Main.java
│   ├── Student.java
│   └── StudentDAO.java
│
├── lib/
│   └── mysql-connector-j-9.7.0.jar
│
├── database.sql
├── README.md
└── .gitignore