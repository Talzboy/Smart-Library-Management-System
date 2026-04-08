import java.time.LocalDate;

public class BorrowTransaction {
    private final String transactionId;
    private final User user;
    private final Book book;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;
    private boolean overdueFlag;
    private boolean notificationSent;

    public BorrowTransaction(String transactionId, User user, Book book, int borrowDurationDays) {
        this.transactionId = transactionId;
        this.user = user;
        this.book = book;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(Math.max(1, borrowDurationDays));
        this.overdueFlag = false;
        this.notificationSent = false;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public User getUser() {
        return user;
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public boolean isOverdue() {
        return !isReturned() && (overdueFlag || LocalDate.now().isAfter(dueDate));
    }

    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void markOverdueForSimulation() {
        this.overdueFlag = true;
    }

    public boolean isNotificationSent() {
        return notificationSent;
    }

    public void markNotificationSent() {
        this.notificationSent = true;
    }

    @Override
    public String toString() {
        return "BorrowTransaction{" +
                "transactionId='" + transactionId + '\'' +
                ", user='" + user.getName() + '\'' +
                ", book='" + book.getTitle() + '\'' +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", overdue=" + isOverdue() +
                '}';
    }
}
