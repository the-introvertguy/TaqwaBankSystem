# Bank Management System 🏦

A **Bank Management System** project developed as a JavaFX-based banking application for managing user accounts, transactions, and administrative operations. This system provides secure user authentication, transaction management, and comprehensive admin controls.

---

## 📝 Project Overview

The **Bank Management System** is a Java-based application designed to manage banking operations efficiently. It provides a user-friendly interface for managing accounts, transactions, and user data. The system includes features such as user registration and login, depositing and withdrawing funds, transferring money between accounts, viewing transaction history, managing user accounts, and administrative controls.

### Features
- **User Registration & Login**: Secure account creation and authentication with SHA-256 password hashing.
- **Dashboard**: View account balance and perform quick operations.
- **Deposit Money**: Add funds to your account with transaction logging.
- **Withdraw Money**: Remove funds from your account (with balance validation).
- **Transfer Money**: Send funds to other registered users.
- **Transaction History**: View all personal transactions with pagination and latest-first sorting.
- **View All Transactions**: Admin feature to monitor all system transactions.
- **Manage Users**: Admin can view all registered users and their details.
- **Edit User Accounts**: Admin can modify user information (name, email, phone).
- **Transaction Logging**: Automatic logging of all transactions with detailed records.
- **User Statistics**: View balance and account information.

---

## 🛠️ Prerequisites

> [!IMPORTANT]  
> This program is designed with **Java** and **JavaFX**. Java 11 or higher is mandatory to compile and run the code.

To run this project, ensure you have the following installed:
- Java Development Kit (JDK) 11 or higher.
- JavaFX SDK (included in most Java distributions).
- Git (to clone the repository).
- A terminal or command-line interface.
- (Optional) Visual Studio Code with Java Extensions for easier development.

---

## 🚀 Getting Started

Follow these steps to clone, compile, and run the project on your local machine.

### 1. Clone the Repository
Clone the repository from GitHub using the following command:

```bash
git clone https://github.com/the-introvertguy/TaqwaBankSystem.git
```

Navigate to the project directory:


### 2. Compilation
If you prefer to compile manually, use the following command:

```bash
javac -d bin src/App.java
```

### 3. Running the Program
Execute the compiled program:

- **On Windows**:
```bash
java -cp bin App
```

- **On Linux/Mac**:
```bash
java -cp bin App
```

### 4. Using the Program
Once the program is running, you'll see the main menu of the Bank Management System.

---

## 📸 Screenshots

### Main Menu/Home Page
The home page provides access to login, registration, and navigation options.

![Home Page](https://media.discordapp.net/attachments/1290981948289847428/1444790185593405683/image.png?ex=692dfd37&is=692cabb7&hm=a7e9a3675abbfe2d391abac20ae01bf26eb2a26947ccb383ca9773ed9fed05f6&=&format=webp&quality=lossless)

### Dashboard
Shows account balance and available transaction options.

![Dashboard](https://media.discordapp.net/attachments/1290981948289847428/1444790161970958497/image.png?ex=692dfd31&is=692cabb1&hm=1c4e40a096d0b9f1bd5d474528690bd502c682157e579f7ad7f656e7eb70cdd0&=&format=webp&quality=lossless)

### Transaction History
Displays all transactions with pagination support.

![Transaction History](https://media.discordapp.net/attachments/1290981948289847428/1444790120808054844/image.png?ex=692dfd27&is=692caba7&hm=1ff30b615de0202b1d271e326465c661a75bf7cfe27070c12f42d0be9a402162&=&format=webp&quality=lossless)

### Admin Panel
Admin dashboard for managing users and transactions.

![Admin Panel](https://media.discordapp.net/attachments/1290981948289847428/1444790081851359232/image.png?ex=692dfd1e&is=692cab9e&hm=cc5e48c5edec6838a03019a899a19cab25fb4b41508752996056f68189218e4d&=&format=webp&quality=lossless)

---

## 🧑‍💻 Usage

### For Regular Users
1. **Register Account**: Click "Register" and enter your details (username, password, full name, email, phone).
2. **Login**: Use your credentials to access your account.
3. **View Balance**: Check your current account balance on the dashboard.
4. **Deposit Money**: Select "Deposit", enter the amount, and confirm the transaction.
5. **Withdraw Money**: Select "Withdraw", ensure sufficient balance, and complete the withdrawal.
6. **Transfer Money**: Choose "Transfer", enter recipient's username and amount.
7. **View Transactions**: Click "View Statement" to see all your transactions with pagination.
8. **Logout**: Click the back button to return to the login page.

### For Admin Users
1. **Admin Login**: Use credentials - Username: `admin`, Password: `admin`
2. **View All Users**: Click "View Accounts" to see all registered users.
3. **View All Transactions**: Click "Transactions" to monitor all system transactions.
4. **Edit User Information**: Click "Edit Account", search for a user, and modify their details.
5. **Manage System**: Access comprehensive admin controls for account and transaction management.
6. **Logout**: Click the back button to return to the login page.

---

## 📚 Code Structure

The project is written in Java with JavaFX for the user interface. Here's an overview of the codebase:

```
src/
├── App.java                      # Application entry point
├── AuthService.java              # User authentication & management
├── User.java                     # User model class
├── Transaction.java              # Transaction model class
├── saveService.java              # Transaction persistence
├── Database.java                 # Database utilities
│
├── Controllers/
│   ├── DashboardController.java
│   ├── DepoAndWithdrawController.java
│   ├── StatementController.java
│   ├── transferPageController.java
│   ├── loginPageController.java
│   ├── registerPageController.java
│   ├── AdminPageController.java
│   ├── ViewAllUserController.java
│   ├── AllTransactionsController.java
│   └── editAccountController.java
│
└── FXML Files/
    ├── dashboard.fxml
    ├── loginPage.fxml
    ├── registerPage.fxml
    ├── depoAndwithdraw.fxml
    ├── statementPage.fxml
    ├── transferPage.fxml
    ├── adminPage.fxml
    ├── viewAllUser.fxml
    ├── allTransactionsPage.fxml
    └── editAccount.fxml

data/
├── users.txt                     # User data storage
└── transactions.txt              # Transaction log
```

---

## 🔐 Security Features

- **Password Hashing**: All passwords are encrypted using SHA-256 algorithm.
- **Data Validation**: Input validation on all user entries.
- **Secure Authentication**: User credentials verified against stored hashed passwords.
- **Transaction Logging**: All transactions are recorded for audit trails.

---

## 💾 Data Storage

### User Data Format (users.txt)
```
username|fullname|password_hash|email|phone|balance
```

### Transaction Data Format (transactions.txt)
```
username|reference|type|amount
```

**Transaction Types:**
- `0` - Deposit
- `1` - Withdraw
- `2` - Transfer

---

## 🎯 Key Features Explained

### Transaction Management
- **Deposit**: Add funds to account with automatic transaction logging.
- **Withdraw**: Remove funds with balance validation.
- **Transfer**: Send money to other users with bidirectional reference logging.

### User Management
- **Registration**: Create new accounts with secure password storage.
- **Login**: Authenticate users with username and password.
- **Profile Management**: View and edit account information.

### Admin Controls
- **User Monitoring**: View all registered users and their details.
- **Transaction Monitoring**: Access all system transactions.
- **Account Editing**: Modify user information as needed.
- **Pagination**: Navigate through large datasets efficiently.

---

## 🔄 Transaction Flow

1. User initiates transaction (deposit, withdraw, or transfer).
2. System validates user balance and transaction amount.
3. Balance is updated in memory.
4. Transaction is logged to `transactions.txt`.
5. User data is updated in `users.txt`.
6. Confirmation message is displayed to user.

---

## 🤝 Contributing

Contributions are welcome! If you'd like to contribute to this project, please follow these steps:

1. Fork the repository.
2. Create a new branch (`git checkout -b feature/your-feature-name`).
3. Make your changes and commit them (`git commit -m "Add your message"`).
4. Push to the branch (`git push origin feature/your-feature-name`).
5. Open a pull request.

---

## 👥 Team Members

This project was developed by:

- **[Md Mehedi Hasan Jihad](https://github.com/introvertGuy)**

---

## 📧 Contact

For any inquiries or suggestions, feel free to reach out:

- **GitHub**: [Your Repository](https://github.com/the-introvertguy)
- **Email**: md.mehedi.jihad@gmail.com

---

## 🙏 Acknowledgments

- **JavaFX Framework** for providing an excellent UI toolkit.
- **Java Community** for tools and resources.
- All contributors and users who have supported this project.

---

## 📄 License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

---

### Happy Banking! 🏦
