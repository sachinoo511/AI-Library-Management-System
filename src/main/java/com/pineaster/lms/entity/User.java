package com.pineaster.lms.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;
    private  String name;
    private String email;
    private String password;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime  createDT = LocalDateTime.now();

    public User(){};

    public User(String name, String email, String password, LocalDateTime createDT) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.createDT = createDT;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreateDT() {
        return createDT;
    }

    public void setCreateDT(LocalDateTime createDT) {
        this.createDT = createDT;
    }
}
