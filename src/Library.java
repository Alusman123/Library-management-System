import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Library { // sir nakaka over stimulate T-T
    private static final int MAX_BORROW = 5;
    private static final String SAVE_FILE = "borrowed.txt";
    private static final String[] GENRES = {"Classics", "Non-Fiction", "Poetry", "Dystopian"};

    private static ArrayList<Book> books = new ArrayList<>();
    private static ArrayList<Book> borrowed = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadBooks();
        loadBorrowed();
        while (true) {
            System.out.println(" === LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("Total books in system: " + Book.getTotalBooks());
            System.out.println("1. Library (borrow a book)");
            System.out.println("2. View borrowed books");
            System.out.println("3. View all available books");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = readInt();

            if (choice == 1) browseLibrary();
            else if (choice == 2) viewBorrowed();
            else if (choice == 3) displayBooks();
            else if (choice == 4) {
                saveBorrowed();
                System.out.println("Exiting the system. Goodbye!");
                break;
            } else
                System.out.println("Invalid choice. Please try again.");
        }
    }

    private static void loadBooks() {
        // Classics
        books.add(new Classic("Pride and Prejudice", "Jane Austen", "A romance about manners and marriage in 19th-century England."));
        books.add(new Classic("Great Expectations", "Charles Dickens", "The story of an orphan named Pip and his rise in society."));
        books.add(new Classic("Jane Eyre", "Charlotte Bronte", "An orphaned governess finds love and independence while uncovering a dark secret."));
        books.add(new Classic("Wuthering Heights", "Emily Bronte", "A stormy tale of love and revenge on the Yorkshire moors."));
        // Non-Fiction
        books.add(new NonFiction("Sapiens", "Yuval Noah Harari", "A brief history of humankind."));
        books.add(new NonFiction("Atomic Habits", "James Clear", "How small habits lead to big changes."));
        books.add(new NonFiction("Educated", "Tara Westover", "A memoir of a woman who grows up in a survivalist family and pursues education."));
        books.add(new NonFiction("The Diary of a Young Girl", "Anne Frank", "The diary of a young girl written while hiding during World War II."));
        // Poetry
        books.add(new Poetry("Milk and Honey", "Rupi Kaur", "Poems about love, loss, and healing."));
        books.add(new Poetry("The Sun and Her Flowers", "Rupi Kaur", "Poems about growth, loss, and self-love."));
        books.add(new Poetry("Leaves of Grass", "Walt Whitman", "A celebration of nature and the individual."));
        books.add(new Poetry("Ariel", "Sylvia Plath", "A collection of poems about identity, pain, and rebirth."));
        // Dystopian
        books.add(new Dystopian("1984", "George Orwell", "A society under constant government surveillance."));
        books.add(new Dystopian("Brave New World", "Aldous Huxley", "A future society controlled through pleasure and conditioning."));
        books.add(new Dystopian("Fahrenheit 451", "Ray Bradbury", "A future where books are banned and burned."));
        books.add(new Dystopian("The Handmaid's Tale", "Margaret Atwood", "A woman struggles to survive in a society that controls women's lives."));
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

    private static ArrayList<Book> displayBooks(String genre) {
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
            System.out.println((i + 1) + ". " + b.getTitle() + " by " + b.getAuthor());
            System.out.println("   " + b.getDescription());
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
            saveBorrowed();
            System.out.println("You borrowed: " + book.getTitle() + " (return within " + book.getLoanDays() + " days)");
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

    // Isinusulat sa borrowed.txt ang titles ng hiniram na libro
    private static void saveBorrowed() {
        try (PrintWriter out = new PrintWriter(new FileWriter(SAVE_FILE))) {
            for (Book b : borrowed) out.println(b.getTitle());
        } catch (IOException e) {
            System.out.println("Could not save data.");
        }
    }

    // Binabasa ang borrowed.txt pagbukas ng program
    private static void loadBorrowed() {
        File f = new File(SAVE_FILE);
        if (!f.exists()) return;
        try (Scanner in = new Scanner(f)) {
            while (in.hasNextLine()) {
                String title = in.nextLine().trim();
                for (Book b : books) {
                    if (b.getTitle().equals(title) && b.borrow()) {
                        borrowed.add(b);
                        break;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load saved data.");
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