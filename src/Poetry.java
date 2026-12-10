public class Poetry extends Book {
    public Poetry(String title, String author, String description) {
        super(title, author, description);
    }
    @Override
    public String getGenre() { 
        return "Poetry"; }
    
}
