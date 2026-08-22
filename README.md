# Student Management System

A beginner Java Object-Oriented Programming project created as part of my Month 3 OOP practice.

This project focuses on applying core OOP concepts by creating and managing multiple `Student` objects through a separate `StudentManager` class.

## Features

* Add students to the student manager
* Display all registered students
* Find a student by student ID
* Change a student's grade
* Validate grades from 0 to 100
* Find and display the student with the highest grade

## OOP Concepts Practiced

* Classes and Objects
* Constructors
* Encapsulation
* Private Fields
* Getters
* Methods
* Object Arrays
* Object Interaction
* Returning Objects from Methods
* Searching Objects
* Basic Data Validation

## Project Structure

```text
Student-Management-System/
├── Main.java
├── Student.java
├── StudentManager.java
└── .gitignore
```

### `Student.java`

Represents an individual student and manages the student's own information and grade.

### `StudentManager.java`

Stores and manages multiple `Student` objects. It is responsible for adding, displaying, searching, updating, and finding the top student.

### `Main.java`

Creates the objects and demonstrates the functionality of the system.

## Example Data

The program currently demonstrates four students:

| Student ID | Name         | Course | Grade |
| ---------- | ------------ | ------ | ----: |
| 100        | Klyde Garcia | BSIT   | 100.0 |
| 101        | Maria Garcia | BSIT   |  90.0 |
| 102        | Jona Garcia  | BSIT   |  97.0 |
| 103        | Lucy Garcia  | BSIT   |  98.0 |

The program then demonstrates searching for a student, changing a grade, and identifying the student with the highest grade.

## Learning Context

This project is part of a personal 30-project Java OOP practice roadmap. The goal is to progressively build the ability to design and implement multi-class Java programs independently.

## Future Improvements

Possible future improvements include:

* Using `ArrayList` instead of a fixed-size array
* Adding student removal
* Adding more student information
* Adding sorting and filtering
* Adding an interactive menu with `Scanner`
* Improving validation and error handling
