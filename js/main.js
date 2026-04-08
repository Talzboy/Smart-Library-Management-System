const UserFactory = require('./UserFactory');
const Book = require('./Book');
const LibrarySystem = require('./LibrarySystem');

const library = LibrarySystem.getInstance();

const student = UserFactory.createUser('student', 'U-100', 'Amina', 'amina@school.edu');
const teacher = UserFactory.createUser('teacher', 'U-200', 'Mr. Diallo', 'diallo@school.edu');

library.addUser(student);
library.addUser(teacher);

library.addBook(new Book('B-10', 'Clean Code', 'Robert C. Martin'));
library.addBook(new Book('B-20', 'Design Patterns', 'GoF'));
library.addBook(new Book('B-30', 'Effective Java', 'Joshua Bloch'));

const tx1 = library.borrowBook('U-100', 'B-10', 7);
const tx2 = library.borrowBook('U-200', 'B-20', 14);

console.log('Active borrowed books:');
library.viewAllActiveBorrowedBooks().forEach((transaction) => {
  console.log(
    `${transaction.transactionId} | ${transaction.user.name} | ${transaction.book.title} | due ${transaction.dueDate
      .toISOString()
      .split('T')[0]}`
  );
});

library.flagTransactionOverdue(tx1.transactionId);
library.notifyOverdueUsers();

library.returnBook(tx2.transactionId);

console.log('\nStudent borrowed books:');
library.viewBorrowedBooksByUser('U-100').forEach((transaction) => {
  console.log(`${transaction.transactionId} | ${transaction.book.title}`);
});
