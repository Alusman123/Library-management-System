public abstract class Book implements Borrowable {
    private String title;
    private String author;
    private String description;
    private boolean available = true;

    private static int totalBooks = 0;

    public Book(String title, String author, String description) {
        this.title = title;
        this.author = author;
        this.description = description;
        totalBooks++;
    }

    public Book(String title, String author) {
        this(title, author, "No description available.");
    }

    public abstract String getGenre();

    public int getLoanDays() {
        return 7;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getDescription() { return description; }

    public static int getTotalBooks() { return totalBooks; }

    @Override
    public boolean borrow() {
        if (!available) return false;
        available = false;
        return true;
    }

    @Override
    public void returnBook() { available = true; }

    @Override
    public boolean isAvailable() { return available; }
}