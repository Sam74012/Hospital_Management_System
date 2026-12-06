# Hospital Management System

A console-based Core Java 17 or later application built for **PCC-CS591 (Object Oriented Programming Lab)**. It implements patient and doctor master-record management using the **MVC + Repository** architecture with immediate input validation, auto-incrementing IDs, and persistent local file storage.

---

## Features

* **Patient & Doctor CRUD:** Create, view all, search by ID, update, and delete records via an interactive CLI menu.
* **Auto-Generated IDs:** Automatically assigns sequential IDs starting from `1` for both patients and doctors.
* **Field-by-Field Input Validation:** Validates non-blank strings, numeric inputs, age (`>=0`), 10-digit phone numbers, and standard blood groups (`A+`, `A-`, `B+`, `B-`, `AB+`, `AB-`, `O+`, `O-`) on the spot before moving to the next prompt.
* **Delete Confirmation:** Displays the full record summary and prompts for `y`/`n` confirmation before deletion.
* **Persistent Local Storage:** Automatically saves records to `data/patients.txt` and `data/doctors.txt` using a pipe-delimited format and reloads them on startup.

---

## Technologies & Java Concepts Used

* **Language:** Core Java 17 or later (Switch expressions, `Optional`, Lambdas & Method References)
* **Architecture:** Model-View-Controller (MVC) + Generic Repository Pattern
* **OOP Principles:** Abstraction (`Person`), Inheritance (`Patient`, `Doctor`), Polymorphism (`getRole()`, `summary()`), Encapsulation (private fields with validated setters)
* **Collections & Generics:** `LinkedHashMap` (insertion-ordered in-memory store), `ArrayList`, generic `IRepository<T, ID>`
* **File I/O & Exception Handling:** `java.nio.file` (`Files`, `Path`), custom unchecked exceptions (`RecordNotFoundException`, `DuplicateRecordException`)

---

## Project Directory Structure

```text
HospitalManagementSystem/
├── .gitignore
├── README.md                       # Project documentation & setup instructions
├── run.sh                          # Build & run script (Linux / macOS / Git Bash)
├── run.bat                         # Build & run script (Windows CMD / PowerShell)
├── data/                           # Auto-created at runtime for persistent storage
│   ├── patients.txt
│   └── doctors.txt
├── out/                            # Auto-created on compilation (.class files)
└── src/
    └── hospital/
        ├── Main.java
        ├── controller/
        │   └── HospitalController.java
        ├── exceptions/
        │   ├── DuplicateRecordException.java
        │   └── RecordNotFoundException.java
        ├── interfaces/
        │   └── IRepository.java
        ├── model/
        │   ├── Doctor.java
        │   ├── Patient.java
        │   └── Person.java
        ├── repository/
        │   ├── DoctorRepository.java
        │   ├── InMemoryRepository.java
        │   └── PatientRepository.java
        └── view/
            └── ConsoleView.java
```

---

## File & Function Reference

| File | Responsibility & Key Functions |
| :--- | :--- |
| `Main.java` | Application entry point (`main`). Wires together repositories, controller, `Scanner`, and `ConsoleView`. |
| `model/Person.java` | Abstract base class holding `id`, `name`, `age`, and `phone`. Includes validated setters (`setName`, `setAge`, `setPhone`), abstract `getRole()`, and `summary()`. |
| `model/Patient.java` | Extends `Person` with `ailment` and `bloodGroup`. Validates fields and overrides `getRole()` and `summary()`. |
| `model/Doctor.java` | Extends `Person` with `specialization` and `roomNumber`. Validates fields and overrides `getRole()` and `summary()`. |
| `interfaces/IRepository.java` | Generic CRUD contract defining `save()`, `findAll()`, `findById()`, `update()`, and `delete()`. |
| `repository/InMemoryRepository.java` | Generic `LinkedHashMap`-backed implementation of `IRepository<T, ID>` enforcing duplicate and missing-record checks. |
| `repository/PatientRepository.java` | Extends `InMemoryRepository<Patient, Integer>`. Provides `create()` with auto-incrementing ID (`1+`) and persists data to `data/patients.txt` via `loadFromFile()`, `saveToFile()`, `escape()`, and `splitEscaped()`. |
| `repository/DoctorRepository.java` | Extends `InMemoryRepository<Doctor, Integer>`. Provides `create()` with auto-incrementing ID (`1+`) and persists data to `data/doctors.txt`. |
| `controller/HospitalController.java` | Coordinates operations between view and repositories (`addPatient`, `getPatients`, `getPatient`, `updatePatient`, `deletePatient`, and corresponding `Doctor` methods). |
| `view/ConsoleView.java` | Handles all console menus and I/O (`start`, `patientMenu`, `doctorMenu`, `addPatient`, `updatePatient`, `deletePatient`, `addDoctor`, `updateDoctor`, `deleteDoctor`) plus immediate input helpers (`readInt`, `readText`, `readAge`, `readPhone`, `readBloodGroup`, `readConfirmation`). |
| `exceptions/RecordNotFoundException.java` | Thrown when querying, updating, or deleting a non-existent ID. |
| `exceptions/DuplicateRecordException.java` | Thrown if a duplicate record ID is inserted into the repository. |
| `run.sh` / `run.bat` | Automated scripts that verify `javac`/`java`, compile all `.java` sources into `out/`, and launch `hospital.Main`. |
| `.gitignore` | Excludes compiled outputs (`out/`, `bin/`, `*.class`), runtime data (`data/`), and IDE/OS metadata from Git. |

---

## Prerequisites

* **JDK 17** or later (`java --version` and `javac --version`)

---

## Compile & Run Instructions

Run all commands from the `HospitalManagementSystem/` root directory.

### Option 1: Using Runner Scripts (Recommended)

* **Linux / macOS / Git Bash:**
  ```bash
  chmod +x run.sh   # First time only
  ./run.sh
  ```

* **Windows (PowerShell):**
  ```powershell
  .\run.bat
  ```

* **Windows (Command Prompt):**
  ```bat
  run.bat
  ```

### Option 2: Manual Compilation & Execution

* **Linux / macOS / Git Bash:**
  ```bash
  mkdir -p out
  javac -d out $(find src -name "*.java")
  java -cp out hospital.Main
  ```

* **Windows (PowerShell):**
  ```powershell
  mkdir -Force out | Out-Null
  $files = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
  javac -d out $files
  java -cp out hospital.Main
  ```