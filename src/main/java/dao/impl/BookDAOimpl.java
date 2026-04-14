package dao.impl;

import dao.BookDAO;
import db.DBUtility;
import model.entity.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAOimpl implements BookDAO {
    @Override
    public boolean addBook(Book book) {
        String sql = "CALL p_add_book(?,?,?,?)";
        try(Connection con = DBUtility.getConnection(); PreparedStatement ps = con.prepareCall(sql)){
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPublished_year());
            ps.setBigDecimal(4, book.getPrice());
            ps.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean updateBook(Book book) {
        String sql = "CALL p_update_book(?,?,?,?,?)";
        try(Connection con = DBUtility.getConnection(); PreparedStatement ps = con.prepareCall(sql)){
            ps.setInt(1, book.getId());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setInt(4, book.getPublished_year());
            ps.setBigDecimal(5, book.getPrice());
            ps.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean deleteBook(Integer id) {
        String sql = "CALL p_delete_book(?)";
        try(Connection con = DBUtility.getConnection(); PreparedStatement ps = con.prepareCall(sql)){
            ps.setInt(1, id);
            ps.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Book> findBooksByAuthor(String author) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM f_find_book_by_author(?)";
        try (Connection con = DBUtility.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, author);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Book b = new Book();
                    b.setId(rs.getInt("id"));
                    b.setTitle(rs.getString("title"));
                    b.setAuthor(rs.getString("author"));
                    b.setPublished_year(rs.getInt("published_year"));
                    b.setPrice(rs.getBigDecimal("price"));
                    books.add(b);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return books;
    }

    @Override
    public List<Book> listAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "select * from f_list_all_book()";
        try(Connection con = DBUtility.getConnection(); CallableStatement cs = con.prepareCall(sql); ResultSet rs = cs.executeQuery()) {

            while (rs.next()){
                Book b = new Book();
                b.setId(rs.getInt("id"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setPublished_year(rs.getInt("published_year"));
                b.setPrice(rs.getBigDecimal("price"));
                books.add(b);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return books;
    }
}
