# NEXBANK Enterprise - Architecture Modernization

NEXBANK is a desktop banking application built with Java Swing and SQL Server. This project represents a comprehensive refactoring and modernization effort to transform a monolithic, tightly-coupled student project into an industry-standard, portfolio-ready codebase that demonstrates clean coding practices, modern design patterns, and SOLID principles.

## 🚀 Key Modernizations & Engineering Practices

### 1. Architectural Separation (MVC + Service + DAO Layers)
The application has been restructured into four distinct layers:
*   **Presentation (View & Controller)**: Swing classes represent only the visual elements. Controllers bind to Views strictly via listener registration methods, keeping UI rendering details decoupled.
*   **Business Logic (Services)**: Performs calculations, validation, and controls transaction coordination. Decoupled from both SQL/JDBC execution and view elements.
*   **Data Access Object (DAO) Layer**: Abstract interfaces define data operations. Implementing classes manage SQL queries and database CRUD operations.
*   **Database**: Connection provider loaded dynamically using properties.

### 2. Dependency Injection (DI)
Rather than hardcoding dependency instantiations (e.g. `new UserService()`) directly inside classes, dependencies are passed through constructor parameters. All classes (DAOs, Services, Controllers, and Views) are bootstrapped and wired together centrally inside the entry point (`Main.java`).

### 3. Cryptographic Security (PBKDF2 Hashing)
Legacy plain-text database authentication has been updated. The application now uses cryptographically secure **PBKDF2 with SHA-256** (with 65,536 iterations and individual random salts) implemented natively in Java.

### 4. Swing GUI Control Encapsulation
Views strictly hide UI components. `JButton` and `JTextField` instances are marked `private`. Controllers query views using specific getters (e.g., `getAmountText()`) and attach event listeners via methods (e.g., `addTransferBtnListener()`), maintaining OOP encapsulation.

---

## 🛠️ Project Structure
```
src/
├── app/
│   └── Main.java                      # App bootstrapper & DI Container
├── controller/                        # View controllers handling action events
├── dao/                               # DAO interfaces and JDBC implementations
├── database/
│   └── DatabaseManager.java           # DB connection helper (reads configuration)
├── exceptions/                        # User-friendly domain exceptions
├── model/                             # Domain models (Customer, Account, etc.)
├── resources/
│   ├── db.properties.example          # Database configuration template
│   └── hero.png                       # Dashboard backdrop
├── security/
│   └── PasswordHasher.java            # Cryptographic PBKDF2 hashing
├── services/                          # Business logic service layer
└── view/                              # Swing UI views
```

---

## 💻 Getting Started

### Prerequisites
*   Java Development Kit (JDK) 11 or higher
*   Microsoft SQL Server
*   Microsoft SQL Server JDBC Driver (`mssql-jdbc`)

### Setup Instructions
1.  **Configure Database Properties**:
    *   Navigate to `src/resources/`
    *   Copy `db.properties.example` to `db.properties`
    *   Open `db.properties` and replace the placeholder database URL, username, and password with your SQL Server credentials.
2.  **Initialize the Database**:
    *   Make sure your SQL Server is running and database `bank_db` is created.
3.  **Compile the Project**:
    ```bash
    javac -d out -cp "/path/to/mssql-jdbc.jar" -sourcepath src src/app/Main.java
    ```
4.  **Run the Application**:
    ```bash
    java -cp "out;/path/to/mssql-jdbc.jar" app.Main
    ```
