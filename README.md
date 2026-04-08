# Smart Library Management System (OOD)

A simplified Library Management System implemented in JavaScript with Object-Oriented Design principles.

## Subsystems

- User management
- Book management
- Borrowing system

## Implemented Classes (JavaScript)

- `User` (abstract)
- `Student`, `Teacher`
- `Book`
- `BorrowTransaction`
- `LibrarySystem`
- `UserFactory`
- `NotificationService`
- `Observer`
- `main.js` (demo)

## Design Patterns Used

1. Factory Pattern
- `UserFactory` creates `Student` and `Teacher` objects from user type input.

2. Singleton Pattern
- `LibrarySystem` is a Singleton using a static instance and `getInstance()`.

3. Observer Pattern (optional requirement)
- `User` implements `Observer`.
- `NotificationService` registers users and sends overdue notifications.

## Features

- Add users and books
- Borrow books
- Return books
- View borrowed books by user
- View all active borrowed books
- Simulate overdue transactions with a flag
- Notify users when books are overdue

## Project Structure

- `js/Observer.js`
- `js/User.js`
- `js/Student.js`
- `js/Teacher.js`
- `js/Book.js`
- `js/BorrowTransaction.js`
- `js/NotificationService.js`
- `js/UserFactory.js`
- `js/LibrarySystem.js`
- `js/main.js`

## Run (JavaScript)

1. Install Node.js 18+.
2. Open terminal in the project root.
3. Run:

```powershell
node js\main.js
```
