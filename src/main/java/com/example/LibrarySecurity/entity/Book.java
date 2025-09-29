package com.example.LibrarySecurity.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "BOOK_TABLE")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(name = "Title_Table")
    String title;
    @Column(name = "Author_Table")
    String author;
    Boolean available = true;

    public Book(){

    }

    public Book( String title,String author,Boolean available) {
        this.title = title;
        this.author = author;
        this.available = available;
    }

    public Book(Object o, String integrationTest, String test, boolean b) {
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", available=" + available +
                '}';
    }
}
