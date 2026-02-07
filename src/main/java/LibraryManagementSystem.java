
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author mohammed
 */
public class LibraryManagementSystem {

    private static Book[] library = new Book[5];
    private static Book[] borrowed = new Book[3];

    private static int bookCount = 0;
    private static int borrowedCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            displayMenu();
            choice = getIntInput("");

            switch (choice) {
                case 1 ->
                    addBook();
                case 2 ->
                    borrowBook();
                case 3 ->
                    returnBook();
                case 4 ->
                    viewLibrary();
                case 5 ->
                    viewBorrowed();
                case 6 ->
                    System.out.println("Exiting program. Goodbye!");
                default ->
                    System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 6);
    }

    private static void displayMenu() {
        System.out.println("\n===== Library Management System =====");
        System.out.println("1. Add Book");
        System.out.println("2. Borrow Book");
        System.out.println("3. Return Book");
        System.out.println("4. View Library Inventory");
        System.out.println("5. View Borrowed Books");
        System.out.println("6. Exit");
    }

    private static void addBook() {
        if (bookCount == library.length) {
            System.out.println("Library is full. Cannot add more than 5 books.");
            return;
        }

        System.out.println("Enter Book ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Book Title: ");
        String title = scanner.nextLine().trim();
        
        System.out.println("Is book available?");
        boolean isAvailable = scanner.nextBoolean();
        scanner.nextLine();

        if (title.isEmpty()) {
            System.out.println("Book title cannot be empty.");
            return;
        }

        for (int i = 0; i < bookCount; i++) {
            if (library[i].getBookId() == id) {
                System.out.println("Duplicate Book ID not allowed.");
                return;
            }
        }

        library[bookCount++] = new Book(id, title, isAvailable);
        System.out.println("Book added successfully.");
    }

    private static void borrowBook() {
        if (borrowedCount == borrowed.length) {
            System.out.println("You cannot borrow more than 3 books.");
            return;
        }

        System.out.println("Enter Book ID to borrow: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
       


        for (int i = 0; i < bookCount; i++) {
            if (library[i].getBookId() == id) {

                if (!library[i].isAvailable()) {
                    System.out.println("This book is not available");
                    return;
                }

                library[i].setAvailable(false);
                borrowed[borrowedCount++] = library[i];
                System.out.println("Book borrowed successfully.");
                return;
            }
        }

        System.out.println("Book not found.");
    }

    private static void returnBook() {
        if (borrowedCount == 0) {
            System.out.println("No books to return.");
            return;
        }

        System.out.println("Enter Book ID to return: ");
        int id = scanner.nextInt();

        for (int i = 0; i < borrowedCount; i++) {
            if (borrowed[i].getBookId() == id) {

                borrowed[i].setAvailable(true);

                for (int j = i; j < borrowedCount - 1; j++) {
                    borrowed[j] = borrowed[j + 1];
                }

                borrowed[--borrowedCount] = null;
                System.out.println("Book returned successfully.");
                return;
            }
        }

        System.out.println("This book was not borrowed.");
    }

    private static void viewLibrary() {
        if (bookCount == 0) {
            System.out.println("Library is empty.");
            return;
        }

        System.out.println("\nLibrary Inventory:");
        for (int i = 0; i < bookCount; i++) {
            System.out.println(library[i]);
        }
    }

    private static void viewBorrowed() {
        if (borrowedCount == 0) {
            System.out.println("No books currently borrowed.");
            return;
        }

        System.out.println("\nBorrowed Books:");
        for (int i = 0; i < borrowedCount; i++) {
            System.out.println(borrowed[i]);
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
              
            }
        }
    }

}
