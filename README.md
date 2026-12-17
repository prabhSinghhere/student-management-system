# Student Management System

A Java Swing desktop application with MySQL (JDBC) for managing student records, marks, and examination details.

## Features
- Add new student records (`AddStudent.java`)
- View and update student details (`StudentDetails.java`, `UpdateStudent.java`)
- Enter and view examination marks (`EnterMarks.java`, `ExaminationDetails.java`, `Marks.java`)
- Main dashboard menu (`Project.java`)

## Setup
1. Create a MySQL database named `studentmanagementsystem` on `127.0.0.1:3306`.
2. Add the MySQL Connector/J `.jar` to your project's build path.
3. Set the `DB_PASSWORD` environment variable (or update `Conn.java`) with your local MySQL password before running `Project.java`.
