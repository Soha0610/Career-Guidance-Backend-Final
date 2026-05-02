package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "users") // FIX: "user" is a reserved word in MySQL; table must be renamed
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    @Column(unique = true, nullable = false)
    private String username; // FIX: Added username field to match frontend auth logic

    private String password; // FIX: Added password field (was missing, causing auth to break)

    private String role; // STUDENT / ADMIN / COUNSELLOR
}
