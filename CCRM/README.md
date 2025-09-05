# Campus Course Registration Management (CCRM)

## 📖 Introduction
This project is a **Java-based console application** that simulates a simple **Campus Course Registration Management System**.  
It allows students to register for courses, record grades, and generate transcripts.

The project demonstrates key Java concepts:
- Object-Oriented Programming (Encapsulation, Inheritance, Polymorphism, Abstraction)
- Collections and Streams
- Exception Handling
- File I/O (CSV, JSON, Backup)
- Recursion (factorial, fibonacci, gcd)
- Singleton + Builder design patterns

---

## 🏗️ Project Structure
edu.ccrm
├── cli
│   └── CCRMApp (main menu-driven application)
│
├── config
│   └── AppConfig (Singleton)
│
├── domain
│   ├── Person (abstract)
│   │    ├── Student
│   │    └── Instructor
│   ├── Name
│   ├── Course
│   ├── Enrollment
│   ├── Semester (enum)
│   └── Grade (enum)
│
├── service
│   ├── StudentService (interface)
│   ├── InMemoryStudentService
│   ├── CourseService (interface)
│   ├── InMemoryCourseService
│   ├── EnrollmentService (interface)
│   ├── InMemoryEnrollmentService
│   ├── TranscriptService (interface)
│   ├── InMemoryTranscriptService
│   ├── NotFoundException
│   ├── DuplicateEnrollmentException
│   └── MaxCreditLimitExceededException
│
├── io
│   └── ImportExportService (CSV/JSON/Backup)
│
└── util
└── RecursionUtil (factorial, fibonacci, gcd)


---

## ⚙️ How to Run
1. Open the project in **IntelliJ IDEA**.
2. Ensure you have Java 8+ installed.
3. Run the main file:  
   src/edu/ccrm/cli/CCRMApp.java
4. Use the **menu-driven interface**:
- Add students
- Add courses
- Enroll students
- Record marks
- Generate transcripts
- Export/import data
- Run recursion utilities

---

## 🧪 Sample Demo
**Adding a student → Adding a course → Enrolling → Recording marks → Transcript**

==== Campus Course Registration Management (CCRM) ====

Manage Students

Manage Courses

Manage Enrollments

Transcripts

Utilities (Recursion Demo)

Import/Export

Exit
Choose option: 1

-- Manage Students --

Add Student

List Students
Choose option: 1
RegNo: 24BCE1001
First Name: Alice
Last Name: Johnson
Email: alice@college.edu

Transcript output:
Transcript for Student 1001
CSE2006 - Java Programming [4 cr] : A (85.0)

GPA: 9.00

---

## 📂 Data Export
- Exports student data to:
    - `exports/students.csv`
    - `exports/students.json`
- Creates timestamped backup folders under `backups/`

---

## 🚀 Technologies Used
- **Java 8+**
- **Jackson (Databind + JSR310)** for JSON serialization
- **Collections Framework**
- **Streams API**
- **File I/O (NIO)**

---

## ✨ Features Implemented
- Student management
- Course management
- Enrollment & marks
- Transcript generation (with GPA calculation)
- Import/Export to CSV & JSON
- Backup folders with timestamps
- Recursion utilities (factorial, fibonacci, gcd)

---

## 👩‍💻 Author
- Name : Jiya Jain
- Reg No: 24MIP10011 
