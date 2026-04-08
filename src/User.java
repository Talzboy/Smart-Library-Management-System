import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class User implements Observer {
    private final String id;
    private final String name;
    private final String email;
    private final List<BorrowTransaction> activeTransactions;

    protected User(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.activeTransactions = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<BorrowTransaction> getActiveTransactions() {
        return Collections.unmodifiableList(activeTransactions);
    }

    public boolean canBorrow() {
        return activeTransactions.size() < getBorrowLimit();
    }

    public void addBorrowTransaction(BorrowTransaction transaction) {
        activeTransactions.add(transaction);
    }

    public void removeBorrowTransaction(BorrowTransaction transaction) {
        activeTransactions.remove(transaction);
    }

    public abstract int getBorrowLimit();

    public abstract String getUserType();

    @Override
    public void update(String message) {
        System.out.println("Notification for " + name + " (" + email + "): " + message);
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", type='" + getUserType() + '\'' +
                '}';
    }
}
