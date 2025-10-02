# Java-JDBC-Employee-Database-App

Employee Database App
Project Overview

The Employee Database App is a Java console application designed to manage employee records efficiently using PostgreSQL as the backend database.
This project demonstrates the integration of Java JDBC with a relational database, allowing real-time CRUD operations (Create, Read, Update, Delete) on employee data.

The application is menu-driven, interactive, and robust, handling user inputs safely and providing clear feedback for every action. It simulates a real-world employee management system, where an organization can keep track of its employees’ information, such as their name, department, and salary.

The project emphasizes best practices in database programming, including:

Using PreparedStatement to prevent SQL injection

Using ResultSet to fetch and display database records

Handling errors and exceptions gracefully

Structuring code in a clean and maintainable way

This project is perfect for beginners and intermediate Java developers who want to strengthen their understanding of Java Database Connectivity, SQL operations, and Maven project structure.

Features Explained

Add Employee

Allows the user to enter Name, Department, and Salary for a new employee.

Data is inserted into the database securely using PreparedStatement.

Ensures input validation to prevent errors like invalid salary or empty fields.

View Employees

Displays all employee records stored in the database.

Uses ResultSet to fetch data and display it in a formatted table with ID, Name, Department, and Salary.

Provides a quick overview of the organization’s workforce.

Update Employee

Enables updating an employee’s information by entering their ID.

Users can modify Name, Department, or Salary.

Provides feedback if the employee ID does not exist.

Delete Employee

Deletes an employee record from the database using the employee’s ID.

Confirms whether the deletion was successful or if the ID was not found.

Menu-Driven Interface

The app runs in a loop, allowing multiple operations until the user chooses to exit.

Handles invalid menu inputs gracefully using try-catch blocks and input parsing.

Technologies Used

Java 17 — Object-oriented programming and JDBC support

PostgreSQL 17 — Relational database management system

JDBC (Java Database Connectivity) — Connects Java applications to PostgreSQL

Maven — Project build tool and dependency management

Learning Outcomes

After completing this project, you will gain:

Practical experience in connecting Java applications to a PostgreSQL database

Hands-on knowledge of CRUD operations in a relational database

Skills to use PreparedStatement and ResultSet for safe and efficient database operations

Experience in handling user input validation and exceptions

Understanding of Maven project structure and dependency management

Confidence in building console-based applications with real database integration

Database Table Structure

The application uses the following table in PostgreSQL:

Column	Data Type	Description
id	SERIAL	Unique employee identifier (Primary Key)
name	VARCHAR(50)	Employee name
department	VARCHAR(50)	Employee department
salary	NUMERIC(10,2)	Employee salary

The id column is auto-incremented.

The other columns are populated by the user through the console interface.

Project Summary

This project is a complete Employee Management System that demonstrates how Java applications can interact with a relational database efficiently.
It reinforces the use of JDBC, PreparedStatement, ResultSet, and exception handling in real-world scenarios.
By following this project, you not only create a working database application but also develop good programming practices that are applicable to more complex software projects.

Acknowledgements

Built with Java JDBC and PostgreSQL

Special thanks to official Java and PostgreSQL documentation for guidance and examples

Thank You

Thank you for reviewing this project!
I hope this Employee Database App provides a clear demonstration of Java and PostgreSQL integration and inspires you to build more database-driven applications.
