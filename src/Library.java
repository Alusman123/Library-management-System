import java.util.ArrayList; 
import java.util.Scanner;

public class Library {
    private static final int MAX_BORROW = 5;
    private static final String[] GENRES = {"Classics", "Non-Fiction", "Poetry", "Dystopian"};

    private static ArrayList<Book> books = new ArrayList<>();
    private static ArrayList<Book> borrowed = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadBooks();
        while (true) {
            System.out.println(" === LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("Total books in system: " + Book.getTotalBooks());
            System.out.println("1. Library (borrow a book)");
            System.out.println("2. View borrowed books");
            System.out.println("3. View all available books");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = readInt();

            if(choice == 1) browseLibrary();
            else if(choice == 2) viewBorrowed();
            else if(choice == 3) displayBooks();
            else if(choice == 4) {
                System.out.println("Exiting the system. Goodbye!");
                break;
            } else 
                System.out.println("Invalid choice. Please try again.");
            }
        }

            private static void loadBooks() {
                books.add(new Classics ("Pride and Prejudice", "Jane Austen", "A romance about manners and marriage in 19th-century England."));
                books.add(new Classics("Great Expectations", "Charles Dickens"));
                books.add(new NonFiction("Sapiens", "Yuval Noah Harari", "A brief history of humankind."));
                books.add(new NonFiction("Atomic Habits", "James Clear", "How small habits lead to big changes."));
                books.add(new Poetry("Milk and Honey", "Rupi Kaur", "Poems about love, loss, and healing."));
                books.add(new Poetry("Leaves of Grass", "Walt Whitman", "A celebration of nature and the individual."));
                books.add(new Dystopian("1984", "George Orwell", "A society under constant government surveillance."));
                books.add(new Dystopian("Brave New World", "Aldous Huxley", "A future society controlled through pleasure and conditioning."));      
         }

         private static void displayBooks() {
            System.out.println("Available books:");
            boolean any = false;
            for (Book b : books) {
                if (b.isAvailable()) {
                    System.out.println("- " + b.getTitle() + " by " + b.getAuthor() + " (" + b.getGenre() + ")");
                    any = true;
                }

            }
            if (!any) {
                System.out.println("No books available.");
            }
         }

            private static Arraylist<Book> displayBooks(String genre){
                ArrayList<Book> list = new ArrayList<>();
                for (Book b : books) {
                    if (b.isAvailable() && b.getGenre().equals(genre)) list.add(b);
            }

            System.out.println(" --- " + genre + " ---");
            if (list.isEmpty()) {
                System.out.println("No available books in " + genre + ".");
                return list;
            }
            for (int i = 0; i < list.size(); i++) {
                Book b = list.get(i);
                System.out.println((i + 1) + "." + b.getTitle() + "by" + b.getAuthor());
                System.out.println(" " + b.getDescription());
            }
            return list;
        }

        private static void browseLibrary() {
            System.out.println("Select a genre: ");
            for (int i = 0; i < GENRES.length; i++) {
                System.out.println((i + 1) + ". " + GENRES[i]);
            }
            System.out.print("Enter your choice: ");
            int g = readInt();
            if (g < 1 || g > GENRES.length) {
                System.out.println("Invalid genre choice.");
                return;
            }

            ArrayList<Book> list = displayBooks(GENRES[g - 1]);
            if (list.isEmpty()) return;

            System.out.print("Select book to borrow (0 to go back): ");
            int n = readInt();
            if (n < 1 || n > list.size()) return;

            borrowBook(list.get(n - 1));
        }

        private static void borrowBook(Book book) {
            if (borrowed.size() >= MAX_BORROW) {
                System.out.println("You have reached the maximum borrow limit of " + MAX_BORROW + " books.");
                return;
            }
            if (book.borrow()) {
                borrowed.add(book);
                System.out.println("You borrowed: " + book.getTitle() + " (return within " + book.getLoanDays() + "days)");
            }
        }

       private static void viewBorrowed() {
        System.out.println("\n--- Borrowed Books ---");
        if (borrowed.isEmpty()) {
            System.out.println("You have no borrowed books.");
            return;
        }
        for (int i = 0; i < borrowed.size(); i++) {
            Book b = borrowed.get(i);
            System.out.println((i + 1) + ". " + b.getTitle() + " [" + b.getGenre()
                    + "] - " + b.getLoanDays() + " days");
        }
        if (borrowed.size() >= MAX_BORROW) {
            System.out.println("You reached maximum borrow limit");
        }
    }

     private static int readInt() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}


        
