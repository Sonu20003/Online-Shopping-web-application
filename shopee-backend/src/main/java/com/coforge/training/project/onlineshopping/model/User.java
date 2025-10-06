package com.coforge.training.project.onlineshopping.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Column(unique = true, nullable = false)
    private String emailId;
    private String address;
    private String mobileNumber;
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    public User() {
    }
}

