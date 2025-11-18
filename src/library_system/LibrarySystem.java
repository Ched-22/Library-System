package library_system;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Library System!");
        Library library = new Library();

        Author author1 = new Author(1, "George Orwell", LocalDate.of(1903, 6, 25));
        Author author2 = new Author(2, "Jane Austen", LocalDate.of(1775, 12, 16));
        Author author3 = new Author(3, "Mark Twain", LocalDate.of(1835, 11, 30));
        
        library.addAuthor(author1);
        library.addAuthor(author2);
        library.addAuthor(author3);

        Book book1 = new Book(1, "1984", author1);
        Book book2 = new Book(2, "Pride and Prejudice", author2);
        Book book3 = new Book(3, "The Adventures of Tom Sawyer", author3);
        Book book4 = new Book(4, "Harry Potter and the Philosopher's Stone", author1);
        Book book5 = new Book(5, "The Old Man and the Sea", author2);
        Book book6 = new Book(6, "To Kill a Mockingbird", author3);
        Book book7 = new Book(7, "The Great Gatsby", author1);
        Book book8 = new Book(8, "Moby Dick", author2);
        Book book9 = new Book(9, "War and Peace", author3);
        Book book10 = new Book(10, "The Catcher in the Rye", author1);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        library.addBook(book5);
        library.addBook(book6);
        library.addBook(book7);
        library.addBook(book8);
        library.addBook(book9);
        library.addBook(book10);

        while (true) {
            System.out.println("\nDo you want to seed the available books?");
            System.out.println("1. Yes");
            System.out.println("2. No");
            int choice = scanner.nextInt();
            
            List<Book> availableBooks = library.getAvailableBooks();

            if (availableBooks.isEmpty()) {
                System.out.println("No available books at the moment.");
                break;
            }

            if (choice == 1) {
                System.out.println("\nAvailable Books: ");
                for (Book book : library.getAvailableBooks()) {
                    System.out.println("ID: " + book.getId() + ", Title: " + book.getTitle() + ", Author: " + book.getAuthor().getName());
                }

                System.out.println("\nEnter the ID of the book you want to loan:");
                int bookId = scanner.nextInt();
                Book choicedBook = library.findBookByIdBook(bookId);

            if (choicedBook != null && choicedBook.isAvailable()) {
                System.out.println("Enter your name:");
                scanner.nextLine(); 
                String clientName = scanner.nextLine();

                library.registerLoan(choicedBook, clientName);
                System.out.println("Book '" + choicedBook.getTitle() + "' has been loaned to " + clientName + ".");

            } else {
                System.out.println("Invalid book ID or the book is not available.");
            }
            } else {                System.out.println("Exiting the system. Goodbye!");
                break;
                
            }
            
        }
        scanner.close();

    }
}
