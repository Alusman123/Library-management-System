import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    static final int MAX_BORROW = 5;
    static ArrayList<Book> library = new ArrayList<>();
    static ArrayList<Book> borrowed = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static String[] genres = {"Classics", "Non-Fiction", "Poetry", "Dystopian"};

    public static void main(String[] args) {
        loadBooks();
        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Library (borrow a book)");
            System.out.println("2. View borrowed books");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            int choice = readInt();

            if (choice == 1) browseLibrary();
            else if (choice == 2) viewBorrowed();
            else if (choice == 3) { System.out.println("Goodbye!"); break; }
            else System.out.println("Invalid choice.");
        }
    }

    static void loadBooks() {
        //library.add(new Book("To be added by Alana")); 16 Books
        //library.add(new Book("To be added by Alana")); 16 Books
        //library.add(new Book("To be added by Alana")); 16 Books
        //library.add(new Book("To be added by Alana")); 16 Books
        //library.add(new Book("To be added by Alana")); 16 Books
        //library.add(new Book("To be added by Alana")); 16 Books
        //library.add(new Book("To be added by Alana")); 16 Books
        //library.add(new Book("To be added by Alana")); 16 Books
        //library.add(new Book("To be added by Cid")); 16 Books
        //library.add(new Book("To be added by Cid")); 16 Books
        //library.add(new Book("To be added by Cid")); 16 Books
        //library.add(new Book("To be added by Cid")); 16 Books
        //library.add(new Book("To be added by Cid")); 16 Books
        //library.add(new Book("To be added by Cid")); 16 Books
        //library.add(new Book("To be added by Cid")); 16 Books
        //library.add(new Book("To be added by Cid")); 16 Books
    }

    