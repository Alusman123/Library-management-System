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

    static void browseLibrary() {
        System.out.println("\nSelect genre:");
        for (int i = 0; i < genres.length; i++) {
            System.out.println((i + 1) + ". " + genres[i]);
        }
        System.out.print("Choose: ");
        int g = readInt();
        if (g < 1 || g > genres.length) {
            System.out.println("Invalid genre.");
            return;
        }

        String genre = genres[g - 1];
        ArrayList<Book> list = new ArrayList<>();
        for (Book b : library) {
            if (b.genre.equals(genre)) list.add(b);
        }
        if (list.isEmpty()) {
            System.out.println("No available books in " + genre + ".");
            return;
        }

        System.out.println("\n--- " + genre + " ---");
        for (int i = 0; i < list.size(); i++) {
            Book b = list.get(i);
            System.out.println((i + 1) + ". " + b.title + " by " + b.author);
            System.out.println("   " + b.description);
        }
        System.out.print("Select book to borrow (0 to go back): ");
        int n = readInt();
        if (n < 1 || n > list.size()) return;

        if (borrowed.size() >= MAX_BORROW) {
            System.out.println("You reached maximum borrow limit");
            return;
        }
        Book chosen = list.get(n - 1);
        borrowed.add(chosen);
        library.remove(chosen);
        System.out.println("You borrowed: " + chosen.title);
    }

    static void viewBorrowed() {
        System.out.println("\n--- Borrowed Books ---");
        if (borrowed.isEmpty()) {
            System.out.println("You have no borrowed books.");
            return;
        }
        for (int i = 0; i < borrowed.size(); i++) {
            System.out.println((i + 1) + ". " + borrowed.get(i).title);
        }
        if (borrowed.size() >= MAX_BORROW) {
            System.out.println("You reached maximum borrow limit");
        }
    }

    static int readInt() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}