package Model;

import java.time.LocalDate;

public class Loan {
    Integer id ;
    Book book;
    Member member;
    LocalDate loanDate;
    LocalDate returnDeadline;
    LocalDate returnDate;
    public Loan(Integer id, Book book, Member member, LocalDate loanDate , LocalDate returnDeadline) {
        this.id = id;
        this.book = book;
        this.member = member;
        this.loanDate = loanDate;
        this.returnDeadline = returnDeadline;
        this.returnDate = null;
    }
public void setReturnDeadline(LocalDate returnDeadline) {
        this.returnDate = returnDeadline;
}
    public Integer getId() {
        return id;
    }
    public Book getBook() {
        return book;
    }
    public Member getMember() {
        return member;
    }
    public boolean isActive() {
        return returnDate == null;
    }
    public void returnBook() {
        returnDate = LocalDate.now();
        book.markAsAvailable();
    }
    public LocalDate getLoanDate() {
        return loanDate;
    }
    public LocalDate getReturnDeadLine() {
        return returnDeadline;
    }
    public LocalDate getReturnDate() {
        return returnDate;
    }

    @Override
    public String toString() {
        return "Loan ID: " + getId() +
                ", Book: [" + book.toString() + "]" +
                ", Member: [" + member.toString() + "]" +
                ", LoanDate: " + getLoanDate() +
                ", ReturnDeadline: " + getReturnDeadLine() +
                ", ReturnDate: " + getReturnDate();
    }
}
