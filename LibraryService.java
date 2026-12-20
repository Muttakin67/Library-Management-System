package service;

import java.util.ArrayList;
import model.Book;

public class LibraryService {
    private final ArrayList<Book> books = new ArrayList<>();

    public boolean addBook(Book book) {
        if (searchBook(book.getBookId()) != null) return false;
        books.add(book);
        return true;
    }

    public Book searchBook(String id) {
        for (Book book : books) {
            if (book.getBookId().equalsIgnoreCase(id)) return book;
        }
        return null;
    }

    public boolean updateBook(String id, String title, String author, String category) {
        Book book = searchBook(id);
        if (book == null) return false;
        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);
        return true;
    }

    public boolean deleteBook(String id) {
        Book book = searchBook(id);
        if (book == null || book.isIssued()) return false;
        books.remove(book);
        return true;
    }

    public boolean issueBook(String id) {
        Book book = searchBook(id);
        if (book == null || book.isIssued()) return false;
        book.setIssued(true);
        return true;
    }

    public boolean returnBook(String id) {
        Book book = searchBook(id);
        if (book == null || !book.isIssued()) return false;
        book.setIssued(false);
        return true;
    }

    public ArrayList<Book> getAllBooks() {
        return books;
    }
}
