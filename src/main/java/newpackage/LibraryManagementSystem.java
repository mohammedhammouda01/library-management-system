package newpackage;

/**
 *
 * @author mohammed
 */

import java.util.*;
        
public class LibraryManagementSystem {
    private BinaryTree<BookIndexEntry> bookIndexTree = new BinaryTree<>();
    private Comparator<BookIndexEntry> bookComparator = new BookIdComparator();
    private ArrayList<Book2> library = new ArrayList<>();
    private ArrayList<Book2> borrowed = new ArrayList<>();
    private Stack<Action> undoStack = new Stack<>();
    private Queue<Request> requestQueue = new LinkedList<>();
    private Scanner sc = new Scanner(System.in);

    // Add Book
    public void addBook() {
        System.out.println("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        if (getBookById(id) != null) {
            System.out.println("Book ID already exists. Cannot add duplicate.");
            return;
        }
        System.out.println("Enter Book Title: ");
        String title = sc.nextLine();
        Book2 book = new Book2(id, title);

        
        library.add(book);

        BookIndexEntry entry = new BookIndexEntry(book);
        bookIndexTree.add(entry, bookComparator);

        undoStack.push(new Action(Action.Type.ADD_BOOK, book, null));

        System.out.println("Book added successfully!");
    }

    // Borrow Book
    public void borrowBook() {
        System.out.println("Enter Book ID to borrow: ");
        int id = sc.nextInt();
        sc.nextLine();
        Book2 book = getBookById(id);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        if (book.isBorrowed()) {
            System.out.println("Book is already borrowed. You may join the waitlist.");
            return;
        }
        System.out.println("Enter your name: ");
        String user = sc.nextLine();
        book.borrow();
        borrowed.add(book);
        undoStack.push(new Action(Action.Type.BORROW, book, user));
        System.out.println("Book borrowed successfully!");
    }

    // Return Book
    public void returnBook() {
        System.out.println("Enter Book ID to return: ");
        int id = sc.nextInt();
        sc.nextLine();
        Book2 book = getBookById(id);
        if (book == null || !book.isBorrowed()) {
            System.out.println("Book is not borrowed or does not exist.");
            return;
        }
        book.returned();
        borrowed.remove(book);
        undoStack.push(new Action(Action.Type.RETURN, book, null));
        String nextUser = book.popWaitlist();
        if (nextUser != null) {
            book.borrow();
            borrowed.add(book);
            System.out.println("Book auto-assigned to " + nextUser + " from waitlist.");
        }
        System.out.println("Book returned successfully!");
    }

    // View Inventory
    public void viewLibrary() {
        System.out.println("Library Inventory:");
        for (Book2 book : library) {
            System.out.println(book);
        }
    }

    public void viewBorrowedBooks() {
        System.out.println("Borrowed Books:");
        if (borrowed.isEmpty()) {
            System.out.println("0 (No books borrowed)");
            return;
        }
        for (Book2 book : borrowed) {
            System.out.println(book);
        }
    }

    // Join Waitlist
    public void joinWaitlist() {
        System.out.println("Enter Book ID to join waitlist: ");
        int id = sc.nextInt();
        sc.nextLine();
        Book2 book = getBookById(id);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        if (!book.isBorrowed()) {
            System.out.println("Book is available. You can borrow it instead.");
            return;
        }
        System.out.println("Enter your name: ");
        String user = sc.nextLine();
        if (book.getWaitlist().contains(user)) {
            System.out.println("You are already in the waitlist.");
            return;
        }
        book.addToWaitlist(user);
        undoStack.push(new Action(Action.Type.JOIN_WAITLIST, book, user));
        System.out.println("Added to waitlist successfully!");
    }

    // Undo Last Action
    public void undoLastAction() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo!");
            return;
        }
        Action action = undoStack.pop();
        Book2 book = action.getBook();
        String user = action.getUser();
        switch (action.getType()) {
            case ADD_BOOK -> {
                library.remove(book);
                bookIndexTree.delete(new BookIndexEntry(book), bookComparator);
                System.out.println("Undo Add Book completed.");
            }
            case BORROW -> {
                book.returned();
                borrowed.remove(book);
                System.out.println("Undo Borrow Book completed.");
            }
            case RETURN -> {
                book.borrow();
                borrowed.add(book);
                System.out.println("Undo Return Book completed.");
            }
            case JOIN_WAITLIST -> {
                book.removeFromWaitlist(user);
                System.out.println("Undo Join Waitlist completed.");
            }
        }
    }

    // Add Request
    public void addRequest() {
        System.out.println("Enter Request Type (BORROW/RETURN): ");
        String typeInput = sc.nextLine().toUpperCase();
        Request.Type type;
        try {
            type = Request.Type.valueOf(typeInput);
        } catch (Exception e) {
            System.out.println("Invalid request type!");
            return;
        }
        System.out.println("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter your name: ");
        String user = sc.nextLine();
        requestQueue.add(new Request(type, id, user));
        System.out.println("Request added successfully!");
    }

    // Process Next Request
    public void processNextRequest() {
        if (requestQueue.isEmpty()) {
            System.out.println("No pending requests!");
            return;
        }
        Request req = requestQueue.poll();
        System.out.println("Processing request: " + req);
        if (req.getType() == Request.Type.BORROW) {
            Book2 book = getBookById(req.getBookId());
            if (book == null) {
                System.out.println("Book not found!");
                return;
            }
            if (book.isBorrowed()) {
                System.out.println("Book is already borrowed. Cannot process borrow.");
            } else {
                book.borrow();
                borrowed.add(book);
                undoStack.push(new Action(Action.Type.BORROW, book, req.getUser()));
                System.out.println("Book borrowed successfully for " + req.getUser());
            }
        } else {
            Book2 book = getBookById(req.getBookId());
            if (book == null || !book.isBorrowed()) {
                System.out.println("Book is not borrowed or does not exist.");
                return;
            }
            book.returned();
            borrowed.remove(book);
            undoStack.push(new Action(Action.Type.RETURN, book, null));
            String nextUser = book.popWaitlist();
            if (nextUser != null) {
                book.borrow();
                borrowed.add(book);
                System.out.println("Book auto-assigned to " + nextUser + " from waitlist.");
            }
            System.out.println("Book returned successfully.");
        }
    }

    // View Pending Requests
    public void viewPendingRequests() {
        if (requestQueue.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }
        System.out.println("Pending Requests:");
        for (Request req : requestQueue) {
            System.out.println(req);
        }
    }

    private Book2 getBookById(int id) {
        for (Book2 book : library) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

 

    public void viewSortedInventory() {
        System.out.println("Library Inventory (Sorted by Book ID):");
        bookIndexTree.inOrder(entry -> {
            System.out.println(entry.bookRef);
        });
    }

    public void searchBookById() {
        System.out.println("Enter Book ID to search: ");
        int id = Integer.parseInt(sc.nextLine());
        Book2 dummy = new Book2(id, "");
        BookIndexEntry temp = new BookIndexEntry(dummy);

        if (bookIndexTree.contains(temp, bookComparator)) {
            System.out.println("Book FOUND!");
        } else {
            System.out.println("Book NOT FOUND!");
        }
    }

  public void findBooksByRange() {
    System.out.println("Enter min Book ID: ");
    int minId = sc.nextInt();
    sc.nextLine();
    System.out.println("Enter max Book ID: ");
    int maxId = sc.nextInt();
    sc.nextLine();

    BookIndexEntry minEntry = new BookIndexEntry(new Book2(minId, ""));
    BookIndexEntry maxEntry = new BookIndexEntry(new Book2(maxId, ""));

    System.out.println("Books in range:");
    bookIndexTree.rangeSearch(minEntry, maxEntry, bookComparator, entry -> {
        System.out.println(entry.bookRef);
    });
}

    public void treeExplorer() {
        System.out.println("--- Tree Explorer ---");
        System.out.println("1. InOrder");
        System.out.println("2. PreOrder");
        System.out.println("3. PostOrder");
        System.out.println("4. Breadth First");
        System.out.println("5. Tree Height");

        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {
            case 1 -> bookIndexTree.inOrder(e -> System.out.println(e.bookRef));
            case 2 -> bookIndexTree.preOrder(e -> System.out.println(e.bookRef));
            case 3 -> bookIndexTree.postOrder(e -> System.out.println(e.bookRef));
            case 4 -> bookIndexTree.breadthTraverse(e -> System.out.println(e.bookRef));
            case 5 -> System.out.println("Tree Height = " + bookIndexTree.height());
            default -> System.out.println("Invalid choice!");
        }
    }

   
    public void menu() {
        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. View Library Inventory");
            System.out.println("5. View Borrowed Books");
            System.out.println("6. Join Waitlist");
            System.out.println("7. Undo Last Action");
            System.out.println("8. Add Request");
            System.out.println("9. Process Next Request");
            System.out.println("10. View Pending Requests");
            System.out.println("11. View Inventory Sorted by Book ID");
            System.out.println("12. Search Book by ID");
            System.out.println("13. Find Books by ID Range");
            System.out.println("14. Tree Explorer");
            System.out.println("15. Exit");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input!");
                continue;
            }

            switch (choice) {
                case 1 -> addBook();
                case 2 -> borrowBook();
                case 3 -> returnBook();
                case 4 -> viewLibrary();
                case 5 -> viewBorrowedBooks();
                case 6 -> joinWaitlist();
                case 7 -> undoLastAction();
                case 8 -> addRequest();
                case 9 -> processNextRequest();
                case 10 -> viewPendingRequests();
                case 11 -> viewSortedInventory();
                case 12 -> searchBookById();
                case 13 -> findBooksByRange();
                case 14 -> treeExplorer();
                case 15 -> { System.out.println("Exiting..."); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    public static void main(String[] args) {
        LibraryManagementSystem ls = new LibraryManagementSystem();
        ls.menu();
    }
}
