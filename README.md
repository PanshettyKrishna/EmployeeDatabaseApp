# Employee Database App (JDBC with MySQL)

## Overview
This is a simple **Java JDBC-based project** that connects to a MySQL database and performs basic **CRUD (Create, Read, Update, Delete)** operations on an Employee table.  
The project is designed to help understand **Java Database Connectivity (JDBC)**, SQL queries, and menu-driven console applications.

---

## Tools & Technologies
- Java (JDK 8+)
- MySQL (or PostgreSQL)
- JDBC Driver
- VS Code / Eclipse / IntelliJ

---

## Features
- Add new employee records  
- View all employees  
- Update employee details (name, salary)  
- Delete an employee record  
- Menu-driven console interface  

---

## How to Run

1. Create a database in MySQL
   `CREATE DATABASE employeedb;
USE employeedb;
CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    salary DOUBLE
);`
2. Add mysql-connector-j JAR file to project build path.
3. Update DB credentials in code.
   `Connection conn = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/employeedb", "root", "yourpassword"
);`
4. Run the program from Main.java.

---

## Author

Panshetty Krishna
