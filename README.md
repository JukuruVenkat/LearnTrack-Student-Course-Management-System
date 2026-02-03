# 📚 LearnTrack – Student & Course Management System

LearnTrack is a **console-based Java application** designed to manage **students, courses, and enrollments** efficiently.  
Built using **Core Java**, the project demonstrates **clean architecture**, **Object-Oriented Programming (OOP)** principles, and **in-memory data handling** without relying on external frameworks.

This project is intended as a **learning-focused backend system**, emphasizing correctness, maintainability, and professional code structure.

---

## 🚀 Key Features

- **Student Management**
    - Add new students
    - Search students by ID
    - Deactivate students
    - View all registered students

- **Course Management**
    - Add and manage courses
    - Search courses by ID
    - Activate / deactivate courses
    - View all courses

- **Enrollment Management**
    - Enroll students into courses
    - Cancel enrollments
    - View all enrollments with status

- **Exception Handling**
    - Custom domain exceptions for invalid operations
    - Graceful handling of invalid inputs

- **Menu-Driven Console UI**
    - Clean and interactive text-based interface
    - Layered UI handlers for each menu

- **In-Memory Persistence**
    - Uses Java Collections (`ArrayList`)
    - No database or external dependencies

---

## 🛠️ Technologies Used

- **Language:** Java (JDK 11+)
- **Core Concepts:**
    - OOP (Encapsulation, Inheritance, Polymorphism)
    - Exception Handling
    - Collections Framework
    - Static utilities and constants
- **Architecture Style:** Layered Architecture

---

## 🧠 Design Principles Followed

- **Separation of Concerns**
    - UI logic, business logic, and data handling are strictly separated

- **Encapsulation**
    - All entity fields are private
    - Accessed via getters/setters

- **Inheritance & Polymorphism**
    - Shared behavior modeled using base classes
    - Method overriding used where applicable

- **Clean Code**
    - No magic numbers or strings
    - Constants centralized
    - Small, readable classes with clear responsibilities

---

## 🏗️ System Architecture

The application follows a **layered architecture**:


---

## 📁 Project Structure

```text
com.airtribe.learntrack
├── entity       # Domain models (Student, Course, Enrollment)
├── repository   # In-memory storage (Data Access Layer)
├── service      # Business logic and validation rules
├── util         # Common utility helper classes
├── exception    # Custom application-specific exceptions
├── enums        # Status constants (ACTIVE, INACTIVE, etc.)
├── constants    # Fixed application-wide variables
├── ui           # Menu handlers and console I/O
└── Main.java    # Application entry point

```

---

## ▶️ How to Run the Application

1. Clone or download the project
2. Open it in **IntelliJ IDEA / Eclipse**
3. Ensure JDK 11 or higher is configured
4. Run `Main.java`
5. Use the console menus to interact with the system

---



## 🎯 Learning Outcomes

This project demonstrates:
- How real-world backend systems are structured
- How to apply OOP concepts correctly
- How to build clean, testable, and extensible Java applications
- How to separate UI, logic, and data responsibilities

---

## 👤 Author

**Venkat Jukuru**

---

## ✅ Final Note

LearnTrack is intentionally built **without frameworks** to strengthen Core Java fundamentals.  
The design allows easy future extension to:
- File-based persistence
- Database integration
- REST APIs using Spring Boot

---

