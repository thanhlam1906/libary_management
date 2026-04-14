package dao;

import model.entity.Book;

import java.util.List;

public interface BookDAO {
    boolean addBook(Book book);
    boolean updateBook(Book book);
    boolean deleteBook(Integer id );
    List<Book> findBooksByAuthor(String author);
    List<Book> listAllBooks();
}
