package library_system;

import java.time.LocalDate;

public class Book {
    private int id;
    private String title;
    private Author author;
    private boolean isAvailable;
    private LocalDate registrationDate;
    private LocalDate updateDate;

    public Book(int id, String title, Author author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
        this.registrationDate = LocalDate.now();
        this.updateDate = LocalDate.now();
    }

    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public Author getAuthor() {
        return author;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void toLoan() {
        this.isAvailable = false;
        this.updateDate = LocalDate.now();
    }

    public void toReturn() {
        this.isAvailable = true;
        this.updateDate = LocalDate.now();
    }
}
