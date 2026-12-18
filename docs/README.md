
# LearnTrack - Student & Course Management System

## Project Description

LearnTrack is a console-based Student and Course Management
System developed using Core Java.

It allows administrators to manage students, courses and
student enrollments.

The project demonstrates Java fundamentals, OOP principles,
ArrayList collections, exception handling and modular design.

## Technologies Used

- Java 17+
- Core Java
- ArrayList
- Object-Oriented Programming
- Exception Handling
- LocalDate

## Features

### Student Management
- Add student
- View all students
- Search student by ID
- Update student
- Deactivate student

### Course Management
- Add course
- View all courses
- Activate course
- Deactivate course

### Enrollment Management
- Enroll student in course
- View student enrollments
- View all enrollments
- Update enrollment status

## Project Structure

- entity: Contains entity classes
- service: Contains business logic
- ui: Contains console interface
- exception: Contains custom exceptions
- util: Contains utility classes
- docs: Contains project documentation

## How to Run

1. Install JDK 17 or later.
2. Clone the repository.
3. Open the project in IntelliJ IDEA or Eclipse.
4. Locate Main.java.
5. Run the Main class.

### Compile Using Terminal

From the project root:

```bash
mkdir out

javac -d out -sourcepath src \
src/com/airtribe/learntrack/ui/Main.java
```

### Run Application

```bash
java -cp out com.airtribe.learntrack.ui.Main
```

## Class Diagram

```mermaid
classDiagram
    Person <|-- Student
    Person <|-- Trainer

    Student "1" --> "*" Enrollment
    Course "1" --> "*" Enrollment

    StudentService --> Student
    CourseService --> Course
    EnrollmentService --> Enrollment

    EnrollmentService --> StudentService
    EnrollmentService --> CourseService
```

## Design Principles

- Encapsulation using private fields and getters/setters.
- Inheritance using Person and Student.
- Polymorphism using method overriding.
- ArrayList for dynamic storage.
- Static methods for ID generation.
- Custom exceptions for missing entities.
- Separation of UI, business logic and entities.

## Data Storage

All application data is stored in memory using ArrayList.
Data is reset whenever the application is restarted.

## Author

Your Name
