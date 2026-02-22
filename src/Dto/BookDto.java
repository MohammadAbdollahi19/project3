package Dto;

import Model.Enum.BookStatus;
import Model.Enum.Genre;

public class BookDto {
    private String title;
    private String author;
    private Genre genre;
    private BookStatus status;
    public BookDto(String title, String author, Genre genre, BookStatus status) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.status = status;
    }
    public String getTitle() {
        return title;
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
    public String toString() {
        return " Title : " +  title + " | " + " Author : " + author + " | " + " Genre : " + genre + " | " + "Status " + status;
    }
}
