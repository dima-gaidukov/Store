package com.example.online_store.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import java.util.Set;

@Entity
@Table(name = "users") // Изменил на нижний регистр
@Data
public class User {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;


    @Column(nullable = false)
    private String password; // В реальном проекте используйте хеширование!

    @Column(nullable = false)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @JsonIgnore
    @ManyToMany(mappedBy = "users")
    private Set<Order> orders;


    public User() {
        // Пустой конструктор обязателен для JPA
    }

    // Дополнительный конструктор (опционально)
    public User(String fullName, String email, String password, String address, Role role) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.address = address;
        this.role = role;
    }
}