package com.pineaster.lms.entity;

import jakarta.persistence.*;

import java.awt.print.Book;
import java.time.LocalDateTime;

@Entity
@Table(name = "browsing_history")
public class BrowsingHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Books books;

    @Column(name = "view_date", nullable = false)
    private LocalDateTime viewDate = LocalDateTime.now();

    // Constructors
    public BrowsingHistory() {}

    public BrowsingHistory(User user, Books books, LocalDateTime viewDate) {
        this.user = user;
        this.books = books;
        this.viewDate = viewDate;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Books getBook() {
        return books;
    }

    public void setBook(Book book) {
        this.books= books;
    }

    public LocalDateTime getViewDate() {
        return viewDate;
    }

    public void setViewDate(LocalDateTime viewDate) {
        this.viewDate = viewDate;
    }
}
