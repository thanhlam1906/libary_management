package model.dto;

import java.math.BigDecimal;
import java.text.DecimalFormat;

public class BookDTO {
    private Integer bookId;
    private String bookTitle;
    private String bookAuthor;
    private Integer bookPublishedYear;
    private BigDecimal price;

    public BookDTO(String bookAuthor, Integer bookId, Integer bookPublishedYear, String bookTitle, BigDecimal price) {
        this.bookAuthor = bookAuthor;
        this.bookId = bookId;
        this.bookPublishedYear = bookPublishedYear;
        this.bookTitle = bookTitle;
        this.price = price;
    }

    public BookDTO() {
    }

    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }

    public String getBookAuthor() {
        return bookAuthor;
    }

    public void setBookAuthor(String bookAuthor) {
        this.bookAuthor = bookAuthor;
    }

    public Integer getBookPublishedYear() {
        return bookPublishedYear;
    }

    public void setBookPublishedYear(Integer bookPublishedYear) {
        this.bookPublishedYear = bookPublishedYear;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "BookDTO{" +
                "bookAuthor='" + bookAuthor + '\'' +
                ", bookId=" + bookId +
                ", bookTitle='" + bookTitle + '\'' +
                ", bookPublishedYear=" + bookPublishedYear +
                ", price=" + price +
                '}';
    }
}
