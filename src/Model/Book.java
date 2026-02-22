package Model;

import Model.Enum.BookStatus;
import Model.Enum.Genre;

public class Book {
    private String title;
    private Integer id ;
    private String author;
    private Genre genre;
    private BookStatus status;

    public Book(String title, Integer id, String author, Genre genre, BookStatus status) {
        this.title = title;
        this.id = id;
        this.author = author;
        this.genre = genre;
        this.status = status;
    }
    public boolean isAvailable() {
        return status == BookStatus.Available;
    }
    public void markAsLoaned (){
        this.status = BookStatus.LOANED;
    }
    public void markAsAvailable(){
        this.status = BookStatus.Available;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getId() {
        return id;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public String getAuthor() {
        return author;
    }
    public Genre getGenre() {
        return genre;
    }
    public BookStatus getStatus() {
        return status;
    }
    public void setGenre(Genre genre) {
        this.genre = genre;
    }
    public void setStatus(BookStatus status) {
        this.status = status;
    }
    public String toString() {
        return "Title : " + getTitle() + ", Id : " + getId() + ", Author : " + getAuthor() + ", Genre : " + getGenre() + ", Status : " + getStatus();
    }
}
