# Smart Loan Management System

A production-ready, desktop-based Loan Management System (LMS) built with Java and MySQL. Features modern UI with FlatLaf, comprehensive analytics with JFreeChart, and robust security with BCrypt and AES-256 encryption.

## Features

- **Modern UI**: FlatLaf IntelliJ Dark/Light theme with custom rounded buttons and focus-glow text fields
- **Dashboard Analytics**: JFreeChart visualizations for Monthly Revenue and Default Rates
- **Loan Engine**: Standard amortization formula with Early Payment Recalculation
- **Risk Management**: Auto-assigns Low/Medium/High risk tags based on credit score (1-100)
- **Security**: BCrypt for password hashing, AES-256 for sensitive data encryption
- **PDF Export**: iText integration for generating reports
- **Input Validation**: Regex-based validation for all UI inputs
- **OOP Architecture**: DAO pattern, Service layer, Encapsulation, Abstraction, Inheritance

## Technology Stack

- **Language**: Java 17
- **Build Tool**: Maven
- **Database**: MySQL 8.0+
- **UI Framework**: Swing with FlatLaf
- **Charting**: JFreeChart
- **PDF Generation**: iText
- **Security**: BCrypt, AES-256

## Project Structure

```
smart-loan/
├── pom.xml                          # Maven dependencies
├── schema.sql                       # Database schema and dummy data
├── config.properties                # Database configuration
├── src/main/java/com/smartloan/
│   ├── Main.java                   # Application entry point
│   ├── model/                      # Entity classes
│   │   ├── AbstractUser.java
│   │   ├── User.java
│   │   ├── Borrower.java
│   │   ├── Loan.java
│   │   ├── PersonalLoan.java
│   │   ├── BusinessLoan.java
│   │   ├── HomeLoan.java
│   │   ├── Transaction.java
│   │   └── ILoanProcessor.java
│   ├── util/                       # Utility classes
│   │   ├── DatabaseConnection.java
│   │   ├── PasswordHasher.java
│   │   ├── DataEncryption.java
│   │   ├── LoanCalculator.java
│   │   └── InputValidator.java
│   ├── dao/                        # Data Access Objects
│   │   ├── UserDAO.java / UserDAOImpl.java
│   │   ├── BorrowerDAO.java / BorrowerDAOImpl.java
│   │   ├── LoanDAO.java / LoanDAOImpl.java
│   │   └── TransactionDAO.java / TransactionDAOImpl.java
│   ├── service/                    # Business Logic Layer
│   │   ├── UserService.java
│   │   ├── BorrowerService.java
│   │   ├── LoanService.java
│   │   ├── TransactionService.java
│   │   └── DashboardService.java
│   ├── controller/                 # MVC Controllers
│   │   ├── LoginController.java
│   │   ├── DashboardController.java
│   │   ├── BorrowerController.java
│   │   └── LoanController.java
│   └── view/                       # UI Components
│       ├── LoginView.java
│       ├── DashboardView.java
│       ├── BorrowerFormView.java
│       └── LoanFormView.java
└── src/main/resources/
    └── config.properties           # Database configuration file
```

## Database Configuration

### Step 1: Create MySQL Database

Open MySQL Workbench or MySQL Command Line and execute:

```sql
CREATE DATABASE smart_loan_db;
USE smart_loan_db;
```

### Step 2: Run Schema Script

Execute the `schema.sql` file to create tables and populate with dummy data:

```bash
mysql -u root -p smart_loan_db < schema.sql
```

Or in MySQL Workbench:
- Open `schema.sql`
- Execute the entire script

The schema includes:
- **Users table**: 3 sample users (admin, manager, officer) with password `admin123`
- **Borrowers table**: 5 sample borrowers with encrypted data
- **Loans table**: 5 sample loans (Personal, Business, Home types)
- **Transactions table**: 10 sample transactions

### Step 3: Configure Database Connection

Edit `src/main/resources/config.properties`:

```properties
# Database URL
db.url=jdbc:mysql://localhost:3306/smart_loan_db

# Database Username
db.username=root

# Database Password
db.password=your_mysql_password
```

**Important**: Replace `root` and `password` with your actual MySQL credentials.

## Installation & Setup

### Prerequisites

- Java Development Kit (JDK) 17 or higher
- Apache Maven 3.6+
- MySQL Server 8.0+
- MySQL Workbench (optional, for database management)

### Build the Project

1. Navigate to the project directory:
```bash
cd NEWLOANSYSTEMJAVA
```

2. Compile with Maven:
```bash
mvn clean compile
```

3. Package the application:
```bash
mvn package
```

This will create an executable JAR file in the `target/` directory.

## Running the Application

### Option 1: Using Maven

```bash
mvn exec:java -Dexec.mainClass="com.smartloan.Main"
```

### Option 2: Using the JAR file

```bash
java -jar target/smart-loan-1.0.0.jar
```

### Option 3: From IDE (IntelliJ IDEA / Eclipse)

1. Import the project as a Maven project
2. Wait for Maven to download dependencies
3. Run `Main.java` from `src/main/java/com/smartloan/Main.java`

## Default Login Credentials

The system comes with pre-configured users:

| Username | Password | Role       |
|----------|----------|------------|
| admin    | admin123 | Admin      |
| manager  | admin123 | Manager    |
| officer  | admin123 | Officer    |

## Usage Guide

### Login

1. Launch the application
2. Enter username and password (use default credentials above)
3. Click "Login" button
4. Toggle between Dark/Light theme using the theme button

### Dashboard

- **Sidebar Navigation**: Access different modules
- **Statistics Cards**: View total borrowers, active loans, revenue, default rate
- **Charts**: Loan type distribution and risk level distribution

### Adding a Borrower

1. Navigate to "👥 Borrowers" from sidebar
2. Fill in the form:
   - First Name, Last Name
   - Email (validated with regex)
   - Phone (validated with regex)
   - Address (encrypted with AES-256)
   - Credit Score (1-100, auto-calculates risk level)
3. Click "Save"

### Creating a Loan

1. Navigate to "💰 Loans" from sidebar
2. Select a borrower from dropdown
3. Choose loan type (Personal, Business, Home)
4. Enter:
   - Principal Amount
   - Interest Rate (%)
   - Term (Months)
   - Start Date
5. Click "Calculate Monthly Payment" to see the calculated amount
6. Click "Save Loan" to create the loan

### Risk Management

The system automatically assigns risk levels based on credit score:
- **Low Risk**: Credit score 75-100
- **Medium Risk**: Credit score 50-74
- **High Risk**: Credit score 1-49

## Security Features

- **Password Hashing**: All passwords are hashed using BCrypt with work factor 12
- **Data Encryption**: Sensitive borrower data (phone, address) encrypted with AES-256
- **Input Validation**: All inputs validated with regex patterns
- **SQL Injection Prevention**: Prepared statements used throughout

## OOP Principles Implemented

### Encapsulation
- All fields are private with public getters/setters
- Data hiding through private methods

### Abstraction
- `AbstractUser` class as base for user types
- `ILoanProcessor` interface for loan processing operations

### Inheritance
- `Loan` base class with subclasses: `PersonalLoan`, `BusinessLoan`, `HomeLoan`
- Each loan type has specific eligibility criteria and limits

### Polymorphism
- Method overriding in loan subclasses
- Interface implementations for loan processing

## Troubleshooting

### Database Connection Error

If you see "Unable to connect to database":
1. Verify MySQL is running
2. Check database name is `smart_loan_db`
3. Verify credentials in `config.properties`
4. Ensure MySQL port is 3306 (or update URL accordingly)

### Class Not Found Error

If you see "Class not found" errors:
1. Run `mvn clean install` to download dependencies
2. Ensure JDK 17 is installed and configured
3. Check JAVA_HOME environment variable

### Login Failed

If login fails:
1. Verify you've run `schema.sql` to create users
2. Use default credentials: admin/admin123
3. Check database connection is working

## Development

### Adding New Features

1. Create model class in `model/` package
2. Create DAO interface and implementation in `dao/` package
3. Create service class in `service/` package
4. Create view component in `view/` package
5. Create controller in `controller/` package
6. Wire everything together in the controller

### Database Schema Changes

1. Update `schema.sql` with new DDL/DML
2. Update model classes to match schema
3. Update DAO implementations
4. Re-run schema.sql on your database

## License

This project is created for academic purposes.

## Support

For issues or questions, please refer to the code documentation or contact the development team.

---

**Smart Loan Management System** - Production-Ready Java Application
