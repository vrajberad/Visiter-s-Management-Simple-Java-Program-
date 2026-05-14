package com.LibraryManageProject;

import java.util.*;

class Book {
    String isbn;
    String title;
    String author;
    boolean isAvailable;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.isAvailable = true; // By default, a new book is available
    }

    @Override
    public String toString() {
        return "ISBN: " + isbn + " | Title: " + title + " | Available: " + isAvailable;
    }
}


public class MyLibrarySystem {
    
    // 1. ArrayList: 
    static ArrayList<Book> bookList = new ArrayList<>();

    // 2. HashMap: 
    static HashMap<String, Book> bookMap = new HashMap<>();

    // 3. HashSet: 
    static HashSet<String> userSet = new HashSet<>();

    // 4. LinkedList (Queue): 
    static Queue<String> waitlistQueue = new LinkedList<>();

    // 5. TreeSet: 
    static TreeSet<String> sortedTitles = new TreeSet<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Pre-loading some data so the library isn't empty when we start
        addBook("101", "Java Programming", "James Gosling");
        addBook("102", "Data Structures", "Robert Lafore");
        addBook("103", "Operating Systems", "Galvin");

        while(true) {
            System.out.println("\n=== 📚 LIBRARY SYSTEM ===");
            System.out.println("1. Add New Book");
            System.out.println("2. Search Book (HashMap)");
            System.out.println("3. View All Sorted (TreeSet)");
            System.out.println("4. Register User (HashSet)");
            System.out.println("5. Borrow a Book");
            System.out.println("6. Return a Book");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            
            int choice = sc.nextInt();
            sc.nextLine(); 
            
            switch(choice) {
                case 1:
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    addBook(isbn, title, "Unknown");
                    break;
                case 2:
                    searchBook();
                    break;
                case 3:
                    viewSortedBooks();
                    break;
                case 4:
                    registerUser();
                    break;

                case 5:
                    borrowBook();
                    break;
                case 6:
                    returnBook();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid Option!");
            }
        }
    }

    // --- METHOD 1: ADD BOOK (Uses ArrayList, HashMap, and TreeSet) ---
    public static void addBook(String isbn, String title, String author) {
        Book newBook = new Book(isbn, title, author);

        bookList.add(newBook);
        
        bookMap.put(isbn, newBook);
        
        sortedTitles.add(title);
        
        System.out.println("Book Added: " + title);
    }

    // --- METHOD 2: SEARCH (Uses HashMap) ---
    public static void searchBook() {
        System.out.print("Enter ISBN to Search: ");
        String isbn = sc.nextLine();
        
        if(bookMap.containsKey(isbn)) {
            System.out.println("Found: " + bookMap.get(isbn));
        } else {
            System.out.println("Book not found!");
        }
    }

    // --- METHOD 3: VIEW SORTED (Uses TreeSet) ---
    public static void viewSortedBooks() {
        System.out.println("\n--- Book Titles (A-Z) ---");
        for(String title : sortedTitles) {
            System.out.println("• " + title);
        }
    }

    // --- METHOD 4: REGISTER USER (Uses HashSet) ---
    public static void registerUser() {
        System.out.print("Enter User ID to Register: ");
        String uid = sc.nextLine();
        
        if(userSet.add(uid)) {
            System.out.println(" User " + uid + " Registered Successfully!");
        } else {
            System.out.println(" Error: User ID already exists!");
        }
    }
    
 // --- METHOD 5: BORROW BOOK (Logic + Queue Interaction) ---
    public static void borrowBook() {
        System.out.print("Enter User ID: ");
        String uid = sc.nextLine();

        if(!userSet.contains(uid)) {
            System.out.println("User not registered! Please register first.");
            return;
        }

        System.out.print("Enter ISBN to Borrow: ");
        String isbn = sc.nextLine();

        if(bookMap.containsKey(isbn)) {
            Book b = bookMap.get(isbn);
            
            if(b.isAvailable) {
                b.isAvailable = false;
                System.out.println(" Success! " + uid + " borrowed '" + b.title + "'");
            } else {
                System.out.println(" Book is currently unavailable.");
                System.out.println("Adding " + uid + " to the Waitlist...");
                
                waitlistQueue.add(uid); 
                System.out.println("📋 Current Waitlist: " + waitlistQueue);
            }
        } else {
            System.out.println("Invalid ISBN.");
        }
    }

    // --- METHOD 6: RETURN BOOK (Queue Processing) ---
    public static void returnBook() {
        System.out.print("Enter ISBN to Return: ");
        String isbn = sc.nextLine();

        if(bookMap.containsKey(isbn)) {
            Book b = bookMap.get(isbn);
            b.isAvailable = true;
            System.out.println(" '" + b.title + "' has been returned.");

   
            if(!waitlistQueue.isEmpty()) {
                
                String nextUser = waitlistQueue.poll();
                
                System.out.println("NOTIFICATION: Hey " + nextUser + "! The book is now available for you.");
                System.out.println("Remaining Waitlist: " + waitlistQueue);
            } else {
                System.out.println("(No one is waiting for books right now.)");
            }

        } else {
            System.out.println("Invalid ISBN.");
        }
    }
}