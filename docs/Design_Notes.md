# Design Notes – LearnTrack Application

This document explains key design decisions made in the LearnTrack project.

---

## 1. Why ArrayList is used instead of Array

ArrayList is used in the repository layer for in-memory storage because:

- The number of students, courses, and enrollments is **not fixed**
- ArrayList provides **dynamic resizing**
- Built-in methods like `add()`, `remove()`, and `size()` simplify code
- Cleaner and more maintainable than manual array handling

**Conclusion:**  
ArrayList is better suited for repositories that manage dynamic data.

---

## 2. Why static is used (Utility Classes)

Static members are used in utility classes like:
- `IdGenerator`
- `InputValidator`
- `Constants`

Reasons:
- Utility behavior does not depend on object state
- Static ensures **single shared logic/state**
- Avoids unnecessary object creation
- Improves memory efficiency

Example:
- ID counters must be shared across the application → static fields

**Conclusion:**  
Static is ideal for shared logic and utility behavior.

---

## 3. Where inheritance helped in the design

Inheritance is used with:
- `Person` → base class
- `Student` and `Trainer` → child classes

Benefits:
- Avoids duplication of common fields (`firstName`, `lastName`)
- Promotes code reuse
- Enables polymorphism via overridden methods like `getDisplayName()`

Example:
- `Person` reference can point to `Student` or `Trainer`
- Correct method is invoked at runtime

**Conclusion:**  
Inheritance simplified the domain model and improved extensibility.

---

## Final Note
The project is structured to be:
- Easy to understand
- Easy to extend
- Aligned with real-world backend design principles
