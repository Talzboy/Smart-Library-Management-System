const Observer = require('./Observer');

class User extends Observer {
  constructor(id, name, email) {
    super();
    if (new.target === User) {
      throw new Error('User is abstract and cannot be instantiated directly.');
    }

    this.id = id;
    this.name = name;
    this.email = email;
    this.activeTransactions = [];
  }

  getBorrowLimit() {
    throw new Error('getBorrowLimit must be implemented by subclasses.');
  }

  getUserType() {
    throw new Error('getUserType must be implemented by subclasses.');
  }

  canBorrow() {
    return this.activeTransactions.length < this.getBorrowLimit();
  }

  addBorrowTransaction(transaction) {
    this.activeTransactions.push(transaction);
  }

  removeBorrowTransaction(transactionId) {
    this.activeTransactions = this.activeTransactions.filter(
      (transaction) => transaction.transactionId !== transactionId
    );
  }

  getActiveTransactions() {
    return [...this.activeTransactions];
  }

  update(message) {
    console.log(`Notification for ${this.name} (${this.email}): ${message}`);
  }
}

module.exports = User;
