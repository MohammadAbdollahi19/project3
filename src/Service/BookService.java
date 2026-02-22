package Service;


import Model.Book;
import Exception.BookNotFoundException;
import Model.Enum.BookStatus;
import Model.Enum.Genre;

import java.util.ArrayList;
import java.util.List;

public class BookService extends BaseService<Book, Integer , String> {
    @Override
    public void updateName(Book book, String name) {
        if (book != null) {
            book.setTitle(name);
        }
        throw new BookNotFoundException("Book not found");
    }
    public void updateGenre(Book book, Genre genre) {
        if (book != null) {
            book.setGenre(genre);
        }
        throw new BookNotFoundException("Book not found");
    }
    public void updateAuthor(Book book, String author) {
        if (book != null) {
            book.setAuthor(author);
        }
        throw new BookNotFoundException("Book not found");
    }
    public void updateStatus(Book book, BookStatus status) {
        if (book != null) {
            book.setStatus(status);
        }
        throw new BookNotFoundException("Book not found");
    }
    @Override
    public Book findByName(String name) {
        for (Book book : items) {
            if (book.getTitle().equals(name)) {
                return book;
            }
        }
        throw new BookNotFoundException("Book not found");
    }
    @Override
    public Book findByID(Integer id) {
        int left = 0;
        int right = items.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midId = items.get(mid).getId();
            if (midId == id) {
                return items.get(mid);
            } else if (midId > id) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        throw new BookNotFoundException("Book not found");
    }
    public List<Book> diaplayByStatus(BookStatus status) {
        List<Book> books = new ArrayList<Book>();
        for (Book book : items) {
            if (book.getStatus() == status) {
                books.add(book);
            }
        }
        if (books.isEmpty()) {
            throw new BookNotFoundException("Book not found");
        }
        return books;
    }
    public List<Book> diaplayByGenre(Genre genre) {
        List<Book> books = new ArrayList<>();
        for (Book book : items) {
            if (book.getGenre() == genre) {
                books.add(book);
            }
        }
        if (books.isEmpty()) {
            throw new BookNotFoundException("Book not found");
        }
        return books;
    }
}
