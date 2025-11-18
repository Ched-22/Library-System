package library_system;

import java.time.LocalDate;

public class Loan {
    private int id;
    private Book book;
    private String clientName;
    private LocalDate loanDate;
    private LocalDate returnDate;
    private boolean isReturned;

    public Loan(int id, Book book, String clientName) {
        this.id = id;
        this.book = book;
        this.clientName = clientName;
        this.loanDate = LocalDate.now();
        this.isReturned = false;
        this.returnDate = null;
        book.toLoan();
    }
}
