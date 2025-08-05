package com.example.online_store.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    @JoinTable(
            name = "order_user", // имя таблицы-связи
            joinColumns = @JoinColumn(name = "order_id"), // столбец для Order
            inverseJoinColumns = @JoinColumn(name = "user_id") // столбец для User
    )
    private Set<User> users;


}
