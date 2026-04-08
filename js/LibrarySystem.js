const BorrowTransaction = require('./BorrowTransaction');
const NotificationService = require('./NotificationService');

class LibrarySystem {
  constructor() {
    if (LibrarySystem.instance) {
      throw new Error('Use LibrarySystem.getInstance() instead of new.');
    }

    this.users = new Map();
    this.books = new Map();
    this.transactions = new Map();
    this.notificationService = new NotificationService();
    this.transactionSequence = 0;
  }

  static getInstance() {
    if (!LibrarySystem.instance) {
      LibrarySystem.instance = new LibrarySystem();
    }
    return LibrarySystem.instance;
  }

  addUser(user) {
    this.users.set(user.id, user);
    this.notificationService.registerObserver(user);
  }

  addBook(book) {
    this.books.set(book.id, book);
  }

  borrowBook(userId, bookId, borrowDurationDays) {
    const user = this.users.get(userId);
    const book = this.books.get(bookId);

    if (!user) {
      throw new Error(`User not found: ${userId}`);
    }

    if (!book) {
      throw new Error(`Book not found: ${bookId}`);
    }

    if (!book.available) {
      throw new Error(`Book is unavailable: ${book.title}`);
    }

    if (!user.canBorrow()) {
      throw new Error(`Borrowing limit reached for user: ${user.name}`);
    }

    const transactionId = `TX-${++this.transactionSequence}`;
    const transaction = new BorrowTransaction(
      transactionId,
      user,
      book,
      borrowDurationDays
    );

    this.transactions.set(transactionId, transaction);
    book.available = false;
    user.addBorrowTransaction(transaction);

    return transaction;
  }

  returnBook(transactionId) {
    const transaction = this.transactions.get(transactionId);

    if (!transaction) {
      throw new Error(`Transaction not found: ${transactionId}`);
    }

    if (transaction.isReturned()) {
      throw new Error(`Book already returned for transaction: ${transactionId}`);
    }

    transaction.markReturned();
    transaction.book.available = true;
    transaction.user.removeBorrowTransaction(transactionId);
  }

  viewBorrowedBooksByUser(userId) {
    const user = this.users.get(userId);

    if (!user) {
      throw new Error(`User not found: ${userId}`);
    }

    return user.getActiveTransactions();
  }

  viewAllActiveBorrowedBooks() {
    return [...this.transactions.values()].filter((transaction) => !transaction.isReturned());
  }

  flagTransactionOverdue(transactionId) {
    const transaction = this.transactions.get(transactionId);

    if (!transaction) {
      throw new Error(`Transaction not found: ${transactionId}`);
    }

    transaction.markOverdueForSimulation();
  }

  notifyOverdueUsers() {
    this.transactions.forEach((transaction) => {
      if (transaction.isOverdue() && !transaction.notificationSent) {
        this.notificationService.notifyOverdue(transaction);
      }
    });
  }
}

LibrarySystem.instance = null;

module.exports = LibrarySystem;
