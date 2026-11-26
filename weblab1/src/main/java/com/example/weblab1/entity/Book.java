package com.example.weblab1.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(name = "publish_year")
    private int publishYear;

    @ManyToOne(optional = false)
    @JoinColumn(name = "author_id")
    private Author author;

    // Задание 10.1
    @Column(length = 500)
    private String description;

    public Book() {
    }

    public Book(String title, int publishYear, Author author) {
        this.title = title;
        this.publishYear = publishYear;
        this.author = author;
    }

    public Long getId() {return id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public int getPublishYear() {return publishYear;}
    public void setPublishYear(int publishYear) {this.publishYear = publishYear;}

    public Author getAuthor() {return author;}
    public void setAuthor(Author author) {this.author = author;}

    // Задание 10.1
    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}
}