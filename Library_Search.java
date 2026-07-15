/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author Owner
 */

public class Main {

    static Scanner input = new Scanner(System.in);

    // List and ArrayList used to store books dynamically
    static ArrayList<Book> books = new ArrayList<>();

    // CSV file name
    static final String FILE_NAME = "books.csv";

    public static void main(String[] args) {

        // Load books from file when program starts
        books.addAll(loadBooks());

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = getChoice();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    viewBooks();
                    break;

                case 3:
                    saveBooks(books);
                    System.out.println("Books saved successfully.");
                    System.out.println("Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    /////////////////////////////////////////////////////
    // MENU DISPLAY
    /////////////////////////////////////////////////////

    public static void displayMenu() {

        System.out.println("\n===== DIGITAL LIBRARY MENU =====");
        System.out.println("1. Add Book");
        System.out.println("2. View Books");
        System.out.println("3. Exit");
        System.out.print("Enter choice: ");
    }

    /////////////////////////////////////////////////////
    // INPUT VALIDATION
    /////////////////////////////////////////////////////

    public static int getChoice() {

        while (!input.hasNextInt()) {

            System.out.println("Please enter a valid number.");
            input.next();
            System.out.print("Enter choice: ");
        }

        int choice = input.nextInt();
        input.nextLine();

        return choice;
    }

    /////////////////////////////////////////////////////
    // ADD BOOK
    /////////////////////////////////////////////////////

    public static void addBook() {

        System.out.println("\nChoose book type:");
        System.out.println("1. Fiction Book");
        System.out.println("2. Reference Book");

        int type = getChoice();

        System.out.print("Enter title: ");
        String title = input.nextLine();

        System.out.print("Enter author: ");
        String author = input.nextLine();

        Book book;

        switch (type) {

            case 1:

                System.out.print("Enter genre: ");
                String genre = input.nextLine();

                book = new FictionBook(title, author, genre);
                break;

            case 2:

                System.out.print("Enter subject: ");
                String subject = input.nextLine();

                book = new ReferenceBook(title, author, subject);
                break;

            default:

                System.out.println("Invalid type. Creating normal book.");
                book = new Book(title, author);
        }

        books.add(book);

        System.out.println("Book added successfully.");
    }

    /////////////////////////////////////////////////////
    // VIEW BOOKS
    /////////////////////////////////////////////////////

    public static void viewBooks() {

        System.out.println("\n===== BOOK LIST =====");

        if (books.isEmpty()) {

            System.out.println("No books found.");

        } else {

            for (Book b : books) {

                System.out.println(b.getDetails());
            }
        }
    }

    /////////////////////////////////////////////////////
    // FILE I/O - SAVE BOOKS
    /////////////////////////////////////////////////////

    public static void saveBooks(List<Book> books) {

        try {

            PrintWriter writer = new PrintWriter(FILE_NAME);

            for (Book book : books) {

                writer.println(
                        book.getTitle() + "," +
                        book.getAuthor()
                );
            }

            writer.close();

        } catch (IOException e) {

            // try/catch exception handling
            System.out.println("File error");
        }
    }

    /////////////////////////////////////////////////////
    // FILE I/O - LOAD BOOKS
    /////////////////////////////////////////////////////

    public static List<Book> loadBooks() {

        List<Book> loadedBooks = new ArrayList<>();

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return loadedBooks;
            }

            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();

                // CSV file processing
                String[] parts = line.split(",");

                if (parts.length == 2) {

                    String title = parts[0];
                    String author = parts[1];

                    loadedBooks.add(new Book(title, author));
                }
            }

            scanner.close();

        } catch (IOException e) {

            System.out.println("File error");
        }

        return loadedBooks;
    }
}

/////////////////////////////////////////////////////
// BASE CLASS
/////////////////////////////////////////////////////

class Book {

    protected String title;
    protected String author;

    public Book(String title, String author) {

        this.title = title;
        this.author = author;
    }

    public String getTitle() {

        return title;
    }

    public String getAuthor() {

        return author;
    }

    // Polymorphism method
    public String getDetails() {

        return title + " by " + author;
    }
}

/////////////////////////////////////////////////////
// CHILD CLASS - FICTION BOOK
/////////////////////////////////////////////////////

class FictionBook extends Book {

    private String genre;

    public FictionBook(String title, String author, String genre) {

        super(title, author);
        this.genre = genre;
    }

    @Override
    public String getDetails() {

        return "[Fiction] " + title +
                " by " + author +
                " | Genre: " + genre;
    }
}

/////////////////////////////////////////////////////
// CHILD CLASS - REFERENCE BOOK
/////////////////////////////////////////////////////

class ReferenceBook extends Book {

    private String subject;

    public ReferenceBook(String title, String author, String subject) {

        super(title, author);
        this.subject = subject;
    }

    @Override
    public String getDetails() {

        return "[Reference] " + title +
                " by " + author +
                " | Subject: " + subject;
    }
}

    
