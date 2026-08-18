# Student Grade Tracker

A console-based Java application developed as an internship project to manage student records, marks, and grades.

The application allows users to add, view, search, update, and delete student records while automatically calculating grades and displaying performance statistics.

## Features

- Add students
- Display all students
- Search for a student
- Update student marks
- Delete students
- Calculate average marks
- Find highest and lowest marks
- Automatic grade calculation
- Input validation

## Technologies Used

- Java
- Object-Oriented Programming
- Arrays
- Methods
- Exception handling

## Project Structure

```text
StudentGradeTracker_Java/
│
├── src/
│   ├── Main.java
│   └── Student.java
│
└── README.md

## Grading System

| Marks | Grade |
|------:|:-----:|
| 90 - 100 | A |
| 80 - 89 | B |
| 70 - 79 | C |
| 60 - 69 | D |
| 0 - 59 | F |


## Testing

The application was tested with different inputs and scenarios to verify that all major features work correctly.

| Test Case | Expected Result | Status |
|---|---|---|
| Add a student | Student is added successfully | Passed |
| Display students | All stored students are displayed | Passed |
| Search existing student | Student details are displayed | Passed |
| Search non-existing student | "Student not found" is displayed | Passed |
| Update student marks | Marks and grade are updated | Passed |
| Delete student | Student is removed successfully | Passed |
| Calculate statistics | Average, highest, and lowest marks are correct | Passed |
| Marks below 0 | Input rejected | Passed |
| Marks above 100 | Input rejected | Passed |
| Non-numeric marks | Invalid input handled without crashing | Passed |
| No students available | Appropriate message displayed | Passed |
| Boundary marks (0, 60, 70, 80, 90, 100) | Correct grades assigned | Passed |


## Future Improvements

- Store student records in a file or database
- Add a graphical user interface
- Add sorting by marks or name
- Export student reports
- Support a larger number of students


## Project Information

**Project:** Student Grade Tracker  
**Language:** Java  
**Project Type:** Console Application  
**Development Approach:** Object-Oriented Programming  

## Author

**Dhiraj Patil**

Computer Engineering Student

## Internship

This project was developed as part of an internship program to practice Java programming, Object-Oriented Programming, data structures, problem solving, and software development practices.
