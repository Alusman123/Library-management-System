public class Classic extends Book {
    public Classic(String title, String author, String description) {
        super(title, author, description);
    }
    public Classic(String title, String author) {
        super(title, author);
    }
    @Override
    public String getGenre() { return "Classics"; }
    @Override
    public int getLoanDays() { return 14; }
}
