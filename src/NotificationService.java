import java.util.HashMap;
import java.util.Map;

public class NotificationService {
    private final Map<String, Observer> observers = new HashMap<>();

    public void registerObserver(User user) {
        observers.put(user.getId(), user);
    }

    public void unregisterObserver(String userId) {
        observers.remove(userId);
    }

    public void notifyUser(String userId, String message) {
        Observer observer = observers.get(userId);
        if (observer != null) {
            observer.update(message);
        }
    }

    public void notifyOverdue(BorrowTransaction transaction) {
        User user = transaction.getUser();
        String message = "Book '" + transaction.getBook().getTitle() +
                "' is overdue. Due date was " + transaction.getDueDate() + ".";
        notifyUser(user.getId(), message);
        transaction.markNotificationSent();
    }
}
