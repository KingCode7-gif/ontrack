# Student Management System

## Project Overview

The Student Management System is a Java-based application designed to help administrators manage student records efficiently. The system allows users to create login credentials, authenticate access, and manage student information through a menu-driven interface.

This project is being developed as a learning project to strengthen Java programming fundamentals, including variables, methods, loops, arrays, validation, and CRUD (Create, Read, Update, Delete) operations.

---

## Features

### Login System

* Create a username and password.
* Authenticate users before granting access.
* Continues prompting for the correct password until entered correctly.

### Student Management

* Add Student
* View All Students
* Search Student by ID
* Update Student Information
* Delete Student Records

### Student Performance

* View Student Marks
* Calculate Average Marks
* Identify Highest Mark
* Display Student Statistics

### Validation

* Prevent empty inputs.
* Ensure Student IDs are unique.
* Validate numeric age input.
* Restrict marks between 0 and 100.

---

## Technologies Used

* Java
* JOptionPane (GUI)
* Arrays
* Loops
* Methods
* Conditional Statements

---

## Learning Objectives

This project was created to improve understanding of:

* Java Fundamentals
* GUI Development with JOptionPane
* Input Validation
* Array Manipulation
* Searching Algorithms
* Updating Records
* Deleting Records
* Program Design and Logic

---

## System Workflow

1. User creates login credentials.
2. User logs into the system.
3. Main menu is displayed.
4. User selects an operation.
5. System processes the request.
6. User returns to the main menu.
7. User exits the application when finished.

---

## Data Storage

Student data is stored using arrays.

The following information is maintained:

* Student ID
* First Name
* Last Name
* Age
* Course
* Marks

Each array index represents a single student record.

Example:

Student 1:

* Student ID: ST001
* First Name: John
* Last Name: Smith
* Age: 20
* Course: Cybersecurity
* Marks: 85

---

## Future Improvements

Potential enhancements include:

* Database Integration (MySQL)
* JavaFX User Interface
* Multiple User Roles
* File Storage
* Report Generation
* Student Attendance Tracking
* Exporting Data to CSV

---

## Project Structure

StudentManagementSystem.java

Contains:

* Login Functionality
* Main Menu
* Student CRUD Operations
* Validation Methods
* Reporting Features

---

## Author

Developed by Duane Lobeko as part of a Java programming learning journey and portfolio development project.

---

## Version

Version 1.0

Initial release featuring:

* Login System
* Student Management Functionality
* Array-Based Data Storage
* GUI Interaction Using JOptionPane
