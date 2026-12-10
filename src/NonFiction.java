public class NonFiction extends Book {
    public NonFiction(String title, String author, String description) {
        super(title, author, description);
    }
    @Override
    public String getGenre() { 
        return "Non-Fiction"; 
    }
    @Override
    public int getLoanDays() { 
        return 10; }
} 