package business;

import dao.BookDAO;
import dao.impl.BookDAOimpl;
import model.dto.BookDTO;
import model.entity.Book;

import javax.xml.namespace.QName;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class BookManagement {
    private final BookDAO dao;

    public BookManagement() {
        dao = new BookDAOimpl();
    }

    public boolean addBook(BookDTO book){
        if(book == null){
            return false;
        }
        Book b = new Book(book.getBookId(), book.getBookTitle(), book.getBookAuthor(),book.getPrice(), book.getBookPublishedYear());
        return dao.addBook(b);
    }
    public boolean updateBook(BookDTO book){
        if(book == null){
            return false;
        }
        Book b = new Book(book.getBookId(), book.getBookTitle(), book.getBookAuthor(),book.getPrice(), book.getBookPublishedYear());
        return dao.updateBook(b);
    }
    public boolean deleteBook(Integer id){
        return dao.deleteBook(id);
    }

    public List<BookDTO> listAllBook(){
        List<BookDTO> dtos = new ArrayList<>();
        for (Book book : dao.listAllBooks()){
            dtos.add(new BookDTO(book.getAuthor(), book.getId(), book.getPublished_year(), book.getTitle(), book.getPrice()));
        }
        return dtos;
    }

    public List<BookDTO> findBookByAuthor(String name){
        List<BookDTO> dtos = new ArrayList<>();
        for (Book book : dao.findBooksByAuthor(name)){
            dtos.add(new BookDTO(book.getAuthor(), book.getId(), book.getPublished_year(), book.getTitle(), book.getPrice()));
        }
        return dtos;
    }
}
