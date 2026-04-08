class BorrowTransaction {
  constructor(transactionId, user, book, borrowDurationDays) {
    this.transactionId = transactionId;
    this.user = user;
    this.book = book;
    this.borrowDate = new Date();
    this.dueDate = new Date(this.borrowDate);
    this.dueDate.setDate(this.dueDate.getDate() + Math.max(1, borrowDurationDays));

    this.returnDate = null;
    this.overdueFlag = false;
    this.notificationSent = false;
  }

  isReturned() {
    return this.returnDate !== null;
  }

  isOverdue() {
    return !this.isReturned() && (this.overdueFlag || new Date() > this.dueDate);
  }

  markReturned() {
    this.returnDate = new Date();
  }

  markOverdueForSimulation() {
    this.overdueFlag = true;
  }

  markNotificationSent() {
    this.notificationSent = true;
  }
}

module.exports = BorrowTransaction;
