# 📚 Library Management System

A **Java Console-Based Library Management System** developed using **Object-Oriented Programming (OOP)** concepts. This project helps manage books and library members with features like book issuing, returning, due date tracking, fine calculation, member tracking, and exception handling.

---

## 🚀 Features

### 📖 Book Management
- Add Normal Books
- Add Reference Books
- Prevent Duplicate Book IDs
- Display Available Books
- Display Issued Books
- Search Book by ID
- Search Book by Title

### 👤 Member Management
- Register New Members
- Display Registered Members
- Track Books Issued by Each Member

### 📚 Book Issue & Return
- Issue Books to Members
- Return Issued Books
- Store Issue Date
- Automatically Set Due Date (15 Days)
- Store Return Date
- Only the Member Who Borrowed the Book Can Return It

### 📅 Due Date Tracking
- Display Remaining Days Before Due Date
- Display Overdue Days if the Due Date Has Passed

### 💰 Fine Management
- ₹5 Fine Per Day After the Due Date
- Automatic Fine Calculation
- Total Fine Collected Report

### ⚠ Exception Handling
- Duplicate Book Exception
- Book Not Available Exception
- Invalid Return Exception
- Invalid User Input Handling
- Illegal Argument Validation

---

# 🛠 Technologies Used

- Java
- IntelliJ IDEA 2026.1.4
- Git
- GitHub

---

# 📂 Project Structure

```
Library_Management_System
│
├── src
│   ├── exception
│   │     ├── BookNotAvailableException.java
│   │     ├── DuplicateBookException.java
│   │     └── InvalidReturnException.java
│   │
│   ├── model
│   │     ├── Book.java
│   │     ├── Member.java
│   │     └── ReferenceBook.java
│   │
│   ├── service
│   │     └── Library.java
│   │
│   └── Main.java
│
├── README.md
└── .gitignore
```

---

# 🧱 OOP Concepts Used

### ✅ Classes & Objects
- Book
- ReferenceBook
- Member
- Library

### ✅ Constructors
Parameterized constructors are used to initialize objects.

### ✅ Encapsulation
Private fields with public getter and setter methods.

### ✅ Inheritance
`ReferenceBook` extends `Book`.

### ✅ Polymorphism
Method overriding using `toString()`.

### ✅ Exception Handling
Custom Exceptions:
- DuplicateBookException
- BookNotAvailableException
- InvalidReturnException

Java Exceptions:
- InputMismatchException
- IllegalArgumentException

---

# 📋 Menu Options

```
1. Register Member
2. Add Book
3. Issue Book
4. Return Book
5. Display Available Books
6. Display Issued Books
7. Display Members
8. Search Book by ID
9. Search Book by Title
10. Library Report
11. Exit
```

---

# 📖 Book Issue Workflow

```
Register Member
        │
        ▼
Add Book
        │
        ▼
Issue Book
        │
        ▼
Issue Date = Today
        │
        ▼
Due Date = Issue Date + 15 Days
        │
        ▼
Return Book
        │
        ▼
Fine Calculation
        │
        ▼
₹5 Per Extra Day
```

---

# 💰 Fine Calculation

```
Fine = Late Days × ₹5
```

### Example

```
Issue Date  : 16-07-2026
Due Date    : 31-07-2026
Return Date : 05-08-2026

Late Days = 5

Fine = ₹25
```

---

# 📊 Sample Library Report

```
======================================
         LIBRARY REPORT
======================================

Total Books        : 10
Available Books    : 7
Issued Books       : 3
Registered Members : 4
Fine Collected     : ₹45
```

---

# 🎯 Learning Outcomes

This project demonstrates:

- Object-Oriented Programming (OOP)
- Exception Handling
- Java Collections (ArrayList)
- Date Handling using LocalDate
- Java Console Application Development
- Input Validation
- Git & GitHub Version Control

---

# 🔮 Future Enhancements

- MySQL Database Integration
- Spring Boot Backend
- React Frontend
- Admin Login
- Member Login
- Email Due Date Notifications
- PDF Receipt Generation
- Barcode Scanner Integration

---

# ▶️ How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Make sure JDK 17 or above is configured.
4. Run `Main.java`.
5. Use the menu to interact with the Library Management System.

---

# 👨‍💻 Author

**Tharun**

Java Full Stack Developer

---

## ⭐ If you like this project, consider giving it a star on GitHub!