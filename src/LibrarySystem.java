import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LibrarySystem {
    private static volatile LibrarySystem instance;

    private final Map<String, User> users;
    private final Map<String, Book> books;
    private final Map<String, BorrowTransaction> transactions;
    private final NotificationService notificationService;
    private int transactionSequence;

    private LibrarySystem() {
        this.users = new HashMap<>();
        this.books = new HashMap<>();
        this.transactions = new HashMap<>();
        this.notificationService = new NotificationService();
        this.transactionSequence = 0;
    }

    public static LibrarySystem getInstance() {
        if (instance == null) {
            synchronized (LibrarySystem.class) {
                if (instance == null) {
                    instance = new LibrarySystem();
                }
            }
        }
        return instance;
    }

    public void addUser(User user) {
        users.put(user.getId(), user);
        notificationService.registerObserver(user);
    }

    public void addBook(Book book) {
        books.put(book.getId(), book);
    }

    public BorrowTransaction borrowBook(String userId, String bookId, int borrowDurationDays) {
        User user = users.get(userId);
        Book book = books.get(bookId);

        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }
        if (book == null) {
            throw new IllegalArgumentException("Book not found: " + bookId);
        }
        if (!book.isAvailable()) {
            throw new IllegalStateException("Book is currently unavailable: " + book.getTitle());
        }
        if (!user.canBorrow()) {
            throw new IllegalStateException("User has reached borrow limit: " + user.getName());
        }

        String transactionId = "TX-" + (++transactionSequence);
        BorrowTransaction transaction = new BorrowTransaction(transactionId, user, book, borrowDurationDays);
        transactions.put(transactionId, transaction);

        book.setAvailable(false);
        user.addBorrowTransaction(transaction);

        return transaction;
    }

    public void returnBook(String transactionId) {
        BorrowTransaction transaction = transactions.get(transactionId);
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction not found: " + transactionId);
        }
        if (transaction.isReturned()) {
            throw new IllegalStateException("Book already returned for transaction: " + transactionId);
        }

        transaction.markReturned(LocalDate.now());
        transaction.getBook().setAvailable(true);
        transaction.getUser().removeBorrowTransaction(transaction);
    }

    public List<BorrowTransaction> viewBorrowedBooksByUser(String userId) {
        User user = users.get(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }

        return user.getActiveTransactions();
    }

    public List<BorrowTransaction> viewAllActiveBorrowedBooks() {
        List<BorrowTransaction> active = new ArrayList<>();
        for (BorrowTransaction transaction : transactions.values()) {
            if (!transaction.isReturned()) {
                active.add(transaction);
            }
        }
        return active;
    }

    public void flagTransactionOverdue(String transactionId) {
        BorrowTransaction transaction = transactions.get(transactionId);
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction not found: " + transactionId);
        }

        transaction.markOverdueForSimulation();
    }

    public void notifyOverdueUsers() {
        for (BorrowTransaction transaction : transactions.values()) {
            if (transaction.isOverdue() && !transaction.isNotificationSent()) {
                notificationService.notifyOverdue(transaction);
            }
        }
    }
}
