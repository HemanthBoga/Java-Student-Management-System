# Java Student Management System

## Overview
A console-based Student Management System built with Core Java, Object-Oriented Programming (OOP), JDBC, and MySQL. It demonstrates full CRUD (Create, Read, Update, Delete) operations, prepared statements, and exception handling.

## Features
- Add new student records with input validation
- View all registered students
- Search student records
- Update student course details
- Delete student records safely using JDBC PreparedStatements

## Tech Stack
- Java (JDK 11+)
- JDBC (Java Database Connectivity)
- MySQL 8+
- SQL

## Project Structure
```
Java-Student-Management-System/
├── sql/
│   └── schema.sql
├── src/
│   ├── Student.java
│   ├── StudentDAO.java
│   └── Main.java
├── .gitignore
├── LICENSE
└── README.md
```

## Setup & Run Instructions
1. **Set up the database:**
   Run `sql/schema.sql` in your MySQL server to create the `student_management` database and `students` table.

2. **Configure database credentials:**
   Update `DB_URL` (`URL`), `DB_USER` (`USER`), and `DB_PASSWORD` (`PASSWORD`) in `src/StudentDAO.java` to match your MySQL configuration.

3. **Compile the project:**
   ```bash
   javac -cp .:mysql-connector-j.jar src/*.java
   ```

4. **Run the application:**
   ```bash
   java -cp .:mysql-connector-j.jar:src Main
   ```
