import java.util.Scanner;

public class App {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);


    System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===" );
    System.out.println("1. Library (borrow a book)");
    System.out.println("2. View borrowed books");
    System.out.println("Choose: ");
    int choice = sc.nextInt();

        if (choice == 1) {
        System.out.println("You chose to borrow a book.");
        
        } else if (choice == 2) {
        System.out.println("You chose to view borrowed books.");

        } else {
        System.out.println("Invalid choice. Please try again.");
        }
    }
}