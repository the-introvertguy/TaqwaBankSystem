# Bank Management System

A JavaFX-based banking application that provides user authentication, account management, and transaction tracking features.

## Features

### User Features
- **User Authentication**: Register new accounts with secure password hashing (SHA-256)
- **Dashboard**: View account balance and transaction history
- **Transactions**:
  - Deposit money
  - Withdraw money
  - Transfer money to other users
- **Transaction History**: View all personal transactions with latest-to-oldest sorting and pagination
- **Account Profile**: View personal information

### Admin Features
- **View All Users**: Browse all registered users with their account details
- **View All Transactions**: Monitor all system transactions
- **Edit User Accounts**: Modify user information (fullname, email, phone)
- **Pagination**: Navigate through users and transactions with next/previous buttons

## Project Structure

```
src/
├── App.java                    # Application entry point
├── AuthService.java            # Authentication & user management
├── User.java                   # User model class
├── Transaction.java            # Transaction model class
├── saveService.java            # Transaction persistence
├── Database.java               # Database utilities
│
├── DashboardController.java    # Main dashboard controller
├── DepoAndWithdrawController.java # Deposit/Withdraw page
├── StatementController.java    # User transaction history
├── transferPageController.java # Money transfer page
├── loginPageController.java    # Login page
├── registerPageController.java # Registration page
├── AdminPageController.java    # Admin dashboard
├── ViewAllUserController.java  # View all users page
├── AllTransactionsController.java # View all transactions
├── editAccountController.java  # Edit account page
│
├── dashboard.fxml              # Main dashboard UI
├── loginPage.fxml              # Login UI
├── registerPage.fxml           # Registration UI
├── depoAndwithdraw.fxml        # Deposit/Withdraw UI
├── statementPage.fxml          # Transaction history UI
├── transferPage.fxml           # Transfer money UI
├── adminPage.fxml              # Admin dashboard UI
├── viewAllUser.fxml            # View users UI
├── allTransactionsPage.fxml    # All transactions UI
├── editAccount.fxml            # Edit account UI
└── kichuekta.fxml              # Home/menu UI
│
data/
└── users.txt                   # User data storage
transactions.txt               # Transaction log
```

## Credentials

### Default Admin Account
- **Username**: admin
- **Password**: admin

### Sample User Accounts
Users can register new accounts through the registration page.

## Installation & Setup

### Quick Start (Recommended)

**Windows Users:**
1. Double-click `RUN.bat` file in the project root
2. The application will automatically compile and launch

**Mac/Linux Users:**
1. Open terminal and navigate to project directory
2. Run: `chmod +x RUN.sh` (first time only)
3. Run: `./RUN.sh`
4. The application will automatically compile and launch

### Manual Setup

1. Clone or extract the project
2. Open in VS Code with Java Extensions installed
3. Compile the project (VS Code Java extension will auto-compile)
4. Run `App.java` to start the application

## How to Use

### For Regular Users

1. **Registration**: Click "Register" on the home page and create a new account
2. **Login**: Enter your credentials to access your dashboard
3. **Dashboard**: View your balance and recent transactions
4. **Deposit**: Click "Deposit" button, enter amount, and confirm
5. **Withdraw**: Click "Withdraw" button, ensure sufficient balance
6. **Transfer**: Click "Transfer" button, enter recipient username and amount
7. **View Transactions**: Click "View Statement" to see all your transactions with pagination
8. **Logout**: Click back button to return to login page

### For Admin

1. **Login**: Use admin credentials (admin/admin)
2. **View Users**: Click "View Accounts" to see all registered users
3. **View Transactions**: Click "Transactions" to see all system transactions
4. **Edit User**: Click "Edit Account" to modify user information
5. **Logout**: Click back button to return to login page

## Technical Details

### Security
- Passwords are hashed using SHA-256 algorithm
- Original passwords are never stored in files

### Data Storage
- User data stored in `users.txt` format: `username|fullname|password_hash|email|phone|balance`
- Transactions stored in `transactions.txt` format: `username|reference|type|amount`
  - Type 0: Deposit
  - Type 1: Withdraw
  - Type 2: Transfer

### Transaction Handling
- Each transaction is logged when completed
- Transfers record only from sender's perspective with recipient in reference field
- Transaction history shows latest transactions first

### Pagination
- Users/Transactions displayed 5 items per page
- Previous button disabled at start, Next button disabled at end

## Key Classes

### User.java
Represents a user account with methods for:
- `deposit(amount)`: Add funds and log transaction
- `withdraw(amount)`: Remove funds and log transaction
- `transfer(recipient, amount)`: Send funds to another user

### Transaction.java
Represents a transaction with:
- username, reference, type, amount
- `getType()`: Returns "Deposit", "Withdraw", or "Transfer"

### AuthService.java
Handles user authentication and management:
- User registration and login
- Password hashing and validation
- Load/save user data
- Load all users

### saveService.java
Manages transaction persistence:
- Save transactions to file
- Load transactions by user
- Load all transactions

## Future Enhancements

- Database integration (MySQL/SQLite)
- Email verification
- Password reset functionality
- Transaction categories
- Monthly statements
- Recurring transfers
- Account settings page
- Multi-currency support

## Technical Stack

- **Language**: Java
- **UI Framework**: JavaFX
- **IDE**: Visual Studio Code
- **Build**: Java compiler (javac)
- **Security**: SHA-256 password hashing

## Troubleshooting

### Application won't start
- Ensure Java 11+ is installed
- Check if all FXML files are in the src folder
- Verify users.txt and transactions.txt exist in data folder

### Login not working
- Verify username and password are correct
- Check if user account exists in users.txt
- For admin, use "admin" for both username and password

### Transactions not saving
- Check if data folder exists and has write permissions
- Verify saveService is properly initialized
- Check file paths in AuthService and saveService classes

## Support

For issues or questions, please review the code comments and error messages in the terminal output.

---

**Version**: 1.0
**Last Updated**: December 1, 2025
