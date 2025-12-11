# Employee Management System (Core Java + MySQL)

A console-based Employee Management System built with Core Java and MySQL. Suitable as a fresher-level project demonstrating OOP, JDBC, CRUD operations, and basic SDLC practices — ideal for Accenture ASE applications.

## Features
- Add / Update / Delete / View employees
- Persistent storage with MySQL
- Layered architecture: UI -> Service -> DAO -> DB

## Setup & Run
1. Ensure Java (JDK 11+) and MySQL are installed.
2. Create database and table by running `database.sql` or let the app create table on first run.
3. Update DB credentials in `src/DBConnection.java`.
4. Compile:
   ```
   javac -d out src/*.java
   ```
5. Run:
   ```
   java -cp out ems.Main
   ```

## Folder Structure
```
Employee-Management-System-Java/
├─ src/
│  ├─ Main.java
│  ├─ Employee.java
│  ├─ EmployeeService.java
│  ├─ EmployeeDAO.java
│  └─ DBConnection.java
├─ database.sql
└─ README.md
```

## Notes
- Change DB username/password in `DBConnection.java`.
- This is a starting point — you can extend with unit tests or a simple web UI.
