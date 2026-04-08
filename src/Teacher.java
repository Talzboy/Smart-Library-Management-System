public class Teacher extends User {
    private static final int BORROW_LIMIT = 5;

    public Teacher(String id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public int getBorrowLimit() {
        return BORROW_LIMIT;
    }

    @Override
    public String getUserType() {
        return "Teacher";
    }
}
