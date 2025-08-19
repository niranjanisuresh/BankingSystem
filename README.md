# Java Banking System

A medium-level Java console banking system project with features including:

- Customer management
- Multiple account types (Savings and Checking)
- Deposit, withdrawal, and transfer functionality
- Interest calculation for savings accounts
- Transaction history tracking

## How to run

1. Compile all Java source files:
javac src/banking/*.java

text

2. Run the main application:

java -cp src banking.BankingSystem

text

3. Follow the console menu to interact with the system.

## Project Structure

src/
└── banking/
├── Account.java
├── CheckingAccount.java
├── Customer.java
├── SavingsAccount.java
├── Transaction.java
└── BankingSystem.java
.gitignore
README.md

text

## Future Enhancements

- Data persistence using files or databases
- Authentication and user roles
- GUI interface with Swing or JavaFX
