# MiniBankSystem
🏦 Mini Banking System (Core Java – Console Application)

A console-based Mini Banking System built using Core Java to demonstrate strong understanding of OOP principles, interfaces, abstraction, polymorphism, and Java Collections.

This project is designed as a practice project for developers with beginner–to–intermediate Java experience who want to build real-world backend logic.

✨ Features

Create Savings Account and Current Account

Deposit money

Withdraw money with business rules

Savings Account:

Minimum balance of ₹1000

Current Account:

Overdraft allowed up to ₹10,000

Transaction recording (Deposit / Withdraw)

Menu-driven console interface

Clean separation of concerns (Service Layer)

🧠 Core Java Concepts Used

Object-Oriented Programming (OOP)

Encapsulation

Abstraction

Inheritance

Polymorphism

Interfaces & Abstract Classes

Java Collections (List, ArrayList)

enum

Java Time API (LocalDate, LocalDateTime)

static, final

Composition (HAS-A relationship)

Menu-driven program using Scanner

🏗️ Project Structure
MiniBankingSystem/
│
├── AccountOperations.java      // Interface (contract)
├── BankAccount.java            // Abstract base class
├── SavingsAccount.java         // Savings account logic
├── CurrentAccount.java         // Current account logic
├── TransactionType.java        // Enum for transaction type
├── Transaction.java            // Transaction model
├── BankService.java            // Service layer (business logic)
└── MainApp.java                // Entry point (console menu)

🔄 Account Rules
Savings Account

Minimum balance must be ₹1000

Withdrawal is denied if balance goes below minimum

Current Account

Balance can go negative

Overdraft allowed up to ₹10,000

Withdrawal denied if overdraft limit exceeded

▶️ How to Run the Project
1️⃣ Compile all files
javac *.java

2️⃣ Run the application
java MainApp

📋 Sample Menu
===== MINI BANKING SYSTEM =====
1. Create Savings Account
2. Create Current Account
3. Deposit
4. Withdraw
5. Exit

🧪 Sample Scenarios to Test

Try withdrawing below ₹1000 from Savings Account

Try withdrawing more than overdraft limit from Current Account

Deposit and withdraw from same account

Create multiple accounts and operate on them

🚀 Learning Outcome

By completing this project, you will:

Write clean, maintainable Core Java code

Understand real-world OOP design

Be comfortable with service-layer architecture

Be better prepared for Spring Boot & backend development

🛠️ Future Enhancements (Optional)

View transaction history per account

Add custom exceptions

Persist data using files or database

Convert to Spring Boot REST API

Add unit tests (JUnit)

👨‍💻 Author

Shivang Jindal
Java & Backend Developer
Practicing clean code, OOP, and system design 🚀
