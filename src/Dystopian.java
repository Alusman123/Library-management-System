public class Dystopian extends Book {
    public Dystopian(String title, String author, String description) {
        super(title, author, description);
    }
    @Override
    public String getGenre() { return "Dystopian"; }
}
