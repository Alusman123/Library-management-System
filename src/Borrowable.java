public interface Borrowable {
    boolean borrow();
    void returnBook();
    boolean isAvailable();
}