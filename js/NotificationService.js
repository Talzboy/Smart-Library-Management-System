class NotificationService {
  constructor() {
    this.observers = new Map();
  }

  registerObserver(user) {
    this.observers.set(user.id, user);
  }

  unregisterObserver(userId) {
    this.observers.delete(userId);
  }

  notifyUser(userId, message) {
    const observer = this.observers.get(userId);
    if (observer) {
      observer.update(message);
    }
  }

  notifyOverdue(transaction) {
    const dueDateStr = transaction.dueDate.toISOString().split('T')[0];
    this.notifyUser(
      transaction.user.id,
      `Book "${transaction.book.title}" is overdue. Due date was ${dueDateStr}.`
    );
    transaction.markNotificationSent();
  }
}

module.exports = NotificationService;
