package model.entity;

import java.math.BigDecimal;
import java.text.DecimalFormat;

public class Book {
    private Integer id;
    private String title;
    private String author;
    private Integer published_year;
    private BigDecimal price;

    public Book(Integer id, String title, String author, BigDecimal price, Integer published_year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
        this.published_year = published_year;
    }

    public Book() {
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPublished_year() {
        return published_year;
    }

    public void setPublished_year(Integer published_year) {
        this.published_year = published_year;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Book{" +
                "author='" + author + '\'' +
                ", id=" + id +
                ", title='" + title + '\'' +
                ", published_year=" + published_year +
                ", price=" + price +
                '}';
    }
}
