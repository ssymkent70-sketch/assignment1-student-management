# Assignment 1: Object-Oriented Student Management System

**Author:** <Your Full Name>
**Student ID:** <Your ID>
**Group:** <Your Group>

---

## A. Project Overview

This project is a Java console application that models a simple university student management system.
It consists of three classes:

- `Student.java` – represents one student (name, ID, major, GPA, credits).
- `Course.java` – represents a course that stores an array of `Student` objects.
- `Main.java` – the driver program that creates objects, updates their data, prints results and processes arrays of students.

**How the project integrates the learned topics:**

- **Data types and variables** – `String`, `int`, `double` are used for student data.
- **Conditions and loops** – `if` statements and `for` loops are used for validation, searching and calculations.
- **Arrays** – an array of `Student` objects is processed in `Main`, and `Course` stores students in an array.
- **Classes, objects, constructors** – `Student` and `Course` are created with constructors.
- **Encapsulation and data hiding** – all fields are `private` and accessed only through getters and setters.
- **Validation and error handling** – setters and methods check invalid data (empty names, GPA outside 0.0–4.0, negative credits, invalid array index).
- **Composition** – a `Course` *has* students.

---

## B. Class Descriptions

### Student class

| Field   | Type   | Description                  |
|---------|--------|------------------------------|
| name    | String | full name of the student     |
| id      | String | student ID                   |
| major   | String | academic program             |
| gpa     | double | current GPA (0.0 – 4.0)      |
| credits | int    | total earned credits         |

**Constructor:** `Student(String name, String id, String major)` sets name, id and major, and initializes `gpa = 0.0` and `credits = 0`.

**Methods:**

- Getters and setters for all fields. Setters validate input and throw `IllegalArgumentException` for invalid values.
- `addCredits(int c)` – increases the student's credits by `c` (must be positive).
- `updateGPA(double newGPA)` – sets a new GPA value.
- `isHonors()` – returns `true` if GPA is 3.5 or higher.
- `toString()` – returns a readable text representation of the student.

### Course class

| Field       | Type      | Description                   |
|-------------|-----------|-------------------------------|
| courseName  | String    | name of the course            |
| instructor  | String    | instructor name               |
| students    | Student[] | array of enrolled students    |

**Constructor:** `Course(String courseName, String instructor, int size)` creates a course with an empty array of the given size.

**Methods:**

- `addStudent(Student s, int index)` – inserts a student into the array; prints an error message if the index is invalid or the student is `null`.
- `courseAverageGPA()` – calculates the average GPA of all enrolled students (empty slots are skipped).
- `highestCreditStudent()` – returns the student with the maximum number of credits.
- `toString()` – returns a course summary (name, instructor, number of enrolled students).

**Composition relationship:** `Course` contains an array of `Student` objects. This is composition (a "has-a" relationship): a course is built from students, and it works with them through their public methods (`getGpa()`, `getCredits()`) without accessing their private fields.

### Main class (static methods)

- `Student getTopStudent(Student[] arr)` – returns the student with the highest GPA.
- `int countHonors(Student[] arr)` – returns the number of honors students.
- `int totalCredits(Student[] arr)` – returns the sum of all students' credits.

---

## C. Instructions to Compile and Run

From the project root:

```bash
cd src
javac *.java
java Main
```

Alternatively, open the project in IntelliJ IDEA, open `Main.java` and click the green **Run** button.

---

## D. Screenshots

### Program output

![Program output](C:\Users\user\Pictures\Screenshots\output.png)

The screenshot demonstrates:

- creation of five students and printing them with `toString()`;
- creation of a course and adding students into it;
- the highest-credit student and the course average GPA;
- the top student, number of honors students and total credits;
- error handling for an invalid index and an invalid GPA.

---

## E. Reflection

In this assignment I learned how to design a program using object-oriented principles in Java. I practiced creating classes with private fields, constructors, getters, setters and utility methods, and I understood how objects can work together through composition when the `Course` class stores an array of `Student` objects. I also learned how to process arrays of objects with loops and conditions, and how to write static methods for calculations such as finding the top student, counting honors students and summing credits. In addition, I practiced a proper Git workflow in IntelliJ IDEA: making meaningful commits, pushing to GitHub and documenting the project in a README file.

The main challenges were handling empty (`null`) elements in the students array, validating indexes and invalid data, and getting used to working with Git and GitHub from IntelliJ. I solved them by adding checks before using array elements and by throwing exceptions for invalid values. Encapsulation was very useful: by making fields private and using validated setters, the data of every `Student` is protected from incorrect values such as a GPA of 5.0 or negative credits. OOP also made the code more organized, reusable and easier to maintain, because each class has one clear responsibility.
