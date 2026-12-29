# Java Student Management System

A console-based Student Management System built with Java and MySQL (JDBC).

## Features
- Add new student records with input validation
- View all registered students
- Search students by name or email
- Update student course
- Delete student records

## Tech Stack
- **Language:** Java
- **Database:** MySQL
- **Connectivity:** JDBC (`mysql-connector-j`)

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

2. **Configure database environment variables:**
   Set the following environment variables (defaults are `jdbc:mysql://localhost:3306/student_management`, `root`, and `""`):
   - `DB_URL`
   - `DB_USER`
   - `DB_PASSWORD`

   **Windows (Command Prompt):**
   ```cmd
   set DB_URL=jdbc:mysql://localhost:3306/student_management
   set DB_USER=root
   set DB_PASSWORD=your_password
   ```

   **Linux / macOS:**
   ```bash
   export DB_URL="jdbc:mysql://localhost:3306/student_management"
   export DB_USER="root"
   export DB_PASSWORD="your_password"
   ```

3. **Compile and run the project:**
   - **Windows (`;`):**
     ```cmd
     javac -cp ".;mysql-connector-j.jar" src\*.java
     java -cp ".;mysql-connector-j.jar;src" Main
     ```
   - **Linux / macOS (`:`):**
     ```bash
     javac -cp ".:mysql-connector-j.jar" src/*.java
     java -cp ".:mysql-connector-j.jar:src" Main
     ```
