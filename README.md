# Assignment 1: Object-Oriented Student Management System

A Java console program that manages students and courses using object-oriented programming.

## A. Project Overview

The program models a university with two classes, **Student** and **Course**, and a driver program **Main** that tests them.

| Class | Purpose |
|---|---|
| `Student` | Stores data about one student: name, ID, major, GPA and credits |
| `Course` | Stores a course name, an instructor and an array of `Student` objects |
| `Main` | Creates students and a course, updates and prints them, and processes an array of students |

**Topics used in the project:**

- **Data types and variables:** `String`, `int`, `double`, `boolean`
- **Conditions:** data validation in setters, honors check, finding the maximum
- **Loops:** `for` loops over arrays
- **Arrays of objects:** `Student[]` in `Course` and in `Main`
- **Classes, objects and constructors**
- **Encapsulation and data hiding:** all fields are `private` and are used only through getters and setters
- **Composition:** a `Course` contains `Student` objects

## B. Class Descriptions

### Student

**Private fields:**

| Field | Type | Meaning |
|---|---|---|
| `name` | `String` | Full name |
| `id` | `int` | Student ID |
| `major` | `String` | Academic program |
| `gpa` | `double` | Current GPA (0.0–4.0) |
| `credits` | `int` | Total earned credits |

**Constructor:** `Student(String name, int id, String major)` sets name, ID and major. GPA starts at `0.0` and credits start at `0`.

**Methods:**

- **Getters and setters** for all fields. `setGpa` accepts only values from 0.0 to 4.0, and `setCredits` does not accept negative numbers.
- `addCredits(int c)` increases credits; only positive values are accepted.
- `updateGPA(double newGPA)` sets a new GPA using `setGpa`, so the same validation is applied.
- `isHonors()` returns `true` if GPA is 3.5 or higher.
- `toString()` returns all student information as text.

### Course

**Private fields:** `courseName`, `instructor`, `students[]` (array of `Student` objects).

**Constructor:** `Course(String courseName, String instructor, int size)` creates an array of the given size. An invalid size is replaced with 1.

**Methods:**

- `addStudent(Student s, int index)` adds a student to the array. It rejects a `null` student and an index outside the array.
- `courseAverageGPA()` returns the average GPA of the enrolled students; empty places (`null`) are skipped.
- `highestCreditStudent()` returns the student with the most credits.
- `toString()` returns a course summary with all students and the average GPA.

**Composition:** a `Course` **has** students. It keeps `Student` objects in its own private array and uses only their public methods (`getGpa()`, `getCredits()`), never their private fields.

### Main

1. Creates five students.
2. Updates their GPAs and credits and prints them with `toString()`.
3. Creates a course, adds the students and prints the highest-credit student and the average GPA.
4. Shows error handling: invalid GPA, negative credits and an invalid index.
5. Uses three static methods on an array of five students:
   - `getTopStudent(Student[] arr)` returns the student with the highest GPA
   - `countHonors(Student[] arr)` returns the number of honors students
   - `totalCredits(Student[] arr)` returns the sum of all credits

## C. Instructions to Compile and Run

```bash
cd src
javac *.java
java Main
```

In IntelliJ IDEA: open `Main.java` and press **Shift + F10**.

## D. Screenshots

![Program output](docs/screenshots/output.png)

**Results:**

- Average course GPA: **3.42**
- Highest-credit student: **Madina** (75 credits)
- Top student by GPA: **Madina** (3.9)
- Honors students: **3** (Aruzhan, Madina, Zauirbek)
- Total credits: **260**
- Invalid data (GPA 5.0, credits -10, index 10) is rejected with an error message.

## E. Reflection

In this assignment I learned how to create classes in Java, write constructors, getters and setters, and override the `toString()` method. I practiced working with arrays of objects and writing static methods that process them. I also understood composition: the `Course` class is built from `Student` objects. Besides Java, I learned how to use Git and GitHub in IntelliJ IDEA and how to make meaningful commits.

The main challenges were switching from C++ to Java syntax and working with empty places in the array, because an empty element is `null` and calling a method on it crashes the program. Encapsulation helped a lot: all fields are private, and every change goes through a setter with a check, so wrong data such as a GPA of 5.0 or negative credits cannot get into an object. This makes the program safer, easier to read and easier to change.