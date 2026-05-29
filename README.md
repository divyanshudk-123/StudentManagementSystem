# Student Management System

A console-based CRUD application in Java to manage student records with file persistence.

## Features

- Add, view, search, update, and delete student records
- Data persists across sessions using Java File I/O (CSV format)
- Input validation with exception handling
- Clean console UI with formatted table output
- OOP design: encapsulation, inheritance principles applied

## Technologies Used

- Java (JDK 11+)
- Object-Oriented Programming (Classes, Encapsulation, Exception Handling)
- Java File I/O (BufferedReader / BufferedWriter)

## How to Run

```bash
# Compile all files
javac *.java

# Run the application
java Main
```

## Project Structure

```
StudentManagementSystem/
├── Main.java            # Entry point, menu loop
├── Student.java         # Student model with CSV serialization
├── StudentManager.java  # CRUD operations and file I/O
└── InputUtil.java       # Input parsing with validation
```

## Sample Usage

```
=================================
   Student Management System
=================================

--- MENU ---
1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
0. Exit
```
