public class Main {
    public static void main(String[] args) {
        LibrarySystem librarySystem = LibrarySystem.getInstance();

        User student = UserFactory.createUser("student", "U-100", "Amina", "amina@school.edu");
        User teacher = UserFactory.createUser("teacher", "U-200", "Mr. Diallo", "diallo@school.edu");

        librarySystem.addUser(student);
        librarySystem.addUser(teacher);

        Book cleanCode = new Book("B-10", "Clean Code", "Robert C. Martin");
        Book designPatterns = new Book("B-20", "Design Patterns", "GoF");
        Book effectiveJava = new Book("B-30", "Effective Java", "Joshua Bloch");

        librarySystem.addBook(cleanCode);
        librarySystem.addBook(designPatterns);
        librarySystem.addBook(effectiveJava);

        BorrowTransaction tx1 = librarySystem.borrowBook("U-100", "B-10", 7);
        BorrowTransaction tx2 = librarySystem.borrowBook("U-200", "B-20", 14);

        System.out.println("Active borrowed books:");
        for (BorrowTransaction transaction : librarySystem.viewAllActiveBorrowedBooks()) {
            System.out.println(transaction);
        }

        librarySystem.flagTransactionOverdue(tx1.getTransactionId());
        librarySystem.notifyOverdueUsers();

        librarySystem.returnBook(tx2.getTransactionId());

        System.out.println("\nStudent borrowed books:");
        for (BorrowTransaction transaction : librarySystem.viewBorrowedBooksByUser("U-100")) {
            System.out.println(transaction);
        }
    }
}
