public class UserFactory {
    private UserFactory() {
    }

    public static User createUser(String type, String id, String name, String email) {
        if (type == null) {
            throw new IllegalArgumentException("User type cannot be null");
        }

        switch (type.trim().toLowerCase()) {
            case "student":
                return new Student(id, name, email);
            case "teacher":
                return new Teacher(id, name, email);
            default:
                throw new IllegalArgumentException("Unsupported user type: " + type);
        }
    }
}
