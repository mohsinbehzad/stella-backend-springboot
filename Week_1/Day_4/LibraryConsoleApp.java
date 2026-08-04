import java.util.ArrayList;
import java.util.Scanner;

/* ============================================================
   ABSTRACTION
   ------------------------------------------------------------
   LibraryItem is an ABSTRACT CLASS. It defines a common
   "template" for anything that can exist in the library
   (Book, Magazine, etc.) but hides the details of HOW each
   item behaves — every subclass MUST provide its own
   implementation of the abstract methods.
   You can never do "new LibraryItem(...)" directly.
   ============================================================ */
abstract class LibraryItem {

    // ---------- ENCAPSULATION ----------
    // Fields are PRIVATE (or protected for subclass access only).
    // Outside classes cannot touch these directly; they must go
    // through public getters/setters. This protects the data.
    private String title;
    private String itemId;
    protected boolean isBorrowed; // protected: accessible to subclasses

    // ---------- CONSTRUCTOR ----------
    // Runs when an object is created; sets up initial state.
    public LibraryItem(String title, String itemId) {
        this.title = title;
        this.itemId = itemId;
        this.isBorrowed = false;
    }

    // Getters / Setters (Encapsulation in action)
    public String getTitle() {
        return title;
    }

    public String getItemId() {
        return itemId;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void borrowItem() {
        isBorrowed = true;
    }

    public void returnItem() {
        isBorrowed = false;
    }

    // ---------- ABSTRACT METHODS ----------
    // No body here — each subclass is FORCED to implement its
    // own version. This is the core of Abstraction.
    public abstract void displayInfo();

    public abstract double calculateFine(int daysLate);
}

/* ============================================================
   INHERITANCE
   ------------------------------------------------------------
   Book "extends" LibraryItem, meaning it inherits all the
   fields/methods of LibraryItem (title, itemId, borrow/return
   logic) and adds its own extra details (author, pages).
   ============================================================ */
class Book extends LibraryItem {

    private String author;

    public Book(String title, String itemId, String author) {
        super(title, itemId); // calls LibraryItem's constructor
        this.author = author;
    }

    // ---------- POLYMORPHISM (Method Overriding) ----------
    // Book gives its OWN version of displayInfo() and
    // calculateFine(), different from Magazine's version below.
    @Override
    public void displayInfo() {
        System.out.println("[Book] \"" + getTitle() + "\" by " + author
                + " (ID: " + getItemId() + ") - "
                + (isBorrowed() ? "Borrowed" : "Available"));
    }

    @Override
    public double calculateFine(int daysLate) {
        // Books: Rs. 10 per day late
        return daysLate * 10.0;
    }
}

/* ============================================================
   INHERITANCE (second subclass)
   ------------------------------------------------------------
   Magazine also extends LibraryItem, but has different extra
   data (issueNumber) and different fine logic.
   ============================================================ */
class Magazine extends LibraryItem {

    private int issueNumber;

    public Magazine(String title, String itemId, int issueNumber) {
        super(title, itemId);
        this.issueNumber = issueNumber;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Magazine] \"" + getTitle() + "\" Issue #" + issueNumber
                + " (ID: " + getItemId() + ") - "
                + (isBorrowed() ? "Borrowed" : "Available"));
    }

    @Override
    public double calculateFine(int daysLate) {
        // Magazines: Rs. 5 per day late (cheaper fine than books)
        return daysLate * 5.0;
    }
}

/* ============================================================
   CLASS & OBJECT + ENCAPSULATION
   ------------------------------------------------------------
   Member is a plain class representing a library member.
   Its data is private and only reachable through getters.
   ============================================================ */
class Member {
    private String name;
    private String memberId;

    public Member(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public String getMemberId() {
        return memberId;
    }
}

/* ============================================================
   CLASS (the "manager" class that ties everything together)
   ------------------------------------------------------------
   Library holds a list of LibraryItem OBJECTS and a list of
   Member OBJECTS, and provides operations on them.
   Because of polymorphism, the ArrayList<LibraryItem> can hold
   BOTH Book objects and Magazine objects at the same time, and
   calling displayInfo() on each automatically runs the correct
   version for that object's actual type.
   ============================================================ */
class Library {
    private ArrayList<LibraryItem> items = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    public void addItem(LibraryItem item) {
        items.add(item);
        System.out.println("Added: " + item.getTitle());
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Registered member: " + member.getName());
    }

    public void showAllItems() {
        System.out.println("\n--- Library Catalog ---");
        if (items.isEmpty()) {
            System.out.println("No items in the library yet.");
            return;
        }
        // Polymorphism: each item.displayInfo() call runs the
        // Book version OR the Magazine version automatically,
        // depending on what the object actually is.
        for (LibraryItem item : items) {
            item.displayInfo();
        }
    }

    public void borrowItem(String itemId) {
        LibraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Item not found.");
        } else if (item.isBorrowed()) {
            System.out.println("Sorry, this item is already borrowed.");
        } else {
            item.borrowItem();
            System.out.println(item.getTitle() + " has been borrowed.");
        }
    }

    public void returnItem(String itemId, int daysLate) {
        LibraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Item not found.");
            return;
        }
        item.returnItem();
        // Polymorphism: calculateFine() behaves differently for
        // a Book vs a Magazine, even though we call it the same way.
        double fine = item.calculateFine(daysLate);
        System.out.println(item.getTitle() + " returned. Days late: " + daysLate
                + " | Fine: Rs. " + fine);
    }

    private LibraryItem findItem(String itemId) {
        for (LibraryItem item : items) {
            if (item.getItemId().equalsIgnoreCase(itemId)) {
                return item;
            }
        }
        return null;
    }
}

/* ============================================================
   MAIN CLASS - console menu / driver code
   ============================================================ */
public class LibraryConsoleApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        // Pre-load some sample OBJECTS built from our CLASSES
        library.addItem(new Book("The Alchemist", "B001", "Paulo Coelho"));
        library.addItem(new Book("Clean Code", "B002", "Robert C. Martin"));
        library.addItem(new Magazine("National Geographic", "M001", 245));
        library.addMember(new Member("Ali Khan", "MEM001"));

        int choice;
        do {
            System.out.println("\n============================");
            System.out.println("   LIBRARY MANAGEMENT MENU");
            System.out.println("============================");
            System.out.println("1. Show all items");
            System.out.println("2. Add a Book");
            System.out.println("3. Add a Magazine");
            System.out.println("4. Register a Member");
            System.out.println("5. Borrow an item");
            System.out.println("6. Return an item");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume leftover newline

            switch (choice) {
                case 1:
                    library.showAllItems();
                    break;

                case 2: {
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Item ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Author: ");
                    String author = scanner.nextLine();
                    library.addItem(new Book(title, id, author));
                    break;
                }

                case 3: {
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Item ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Issue Number: ");
                    int issue = scanner.nextInt();
                    scanner.nextLine();
                    library.addItem(new Magazine(title, id, issue));
                    break;
                }

                case 4: {
                    System.out.print("Member Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Member ID: ");
                    String memId = scanner.nextLine();
                    library.addMember(new Member(name, memId));
                    break;
                }

                case 5: {
                    System.out.print("Enter Item ID to borrow: ");
                    String id = scanner.nextLine();
                    library.borrowItem(id);
                    break;
                }

                case 6: {
                    System.out.print("Enter Item ID to return: ");
                    String id = scanner.nextLine();
                    System.out.print("Days late (0 if on time): ");
                    int daysLate = scanner.nextInt();
                    scanner.nextLine();
                    library.returnItem(id, daysLate);
                    break;
                }

                case 7:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }

        } while (choice != 7);

        scanner.close();
    }
}