package com.example.online_store.model;

import jakarta.persistence.*;
import com.example.online_store.model.Order;
import lombok.Data;  // Lombok для генерации геттеров/сеттеров
import java.util.List;  // Для списка заказов
import java.util.Set;
import com.example.online_store.model.Role; // ✅ Ваш enum



@Entity  // Помечаем класс как JPA-сущность (будет таблица в БД)
@Table(name = "Users")   // Название таблицы в БД (users, а не user — избегаем SQL-ключевых слов)
@Data  // Lombok: автоматически генерирует геттеры, сеттеры, toString(), equals(), hashCode()
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Автоинкремент (для MySQL/PostgreSQL)
    private Long id;

    @Column(name = "full_name", nullable = false)  // В БД поле будет full_name
    private String fullName;

    @Column(nullable = false, unique = true)  // Ограничения: не null и уникальность
    private String email;

    @Column(nullable = false) // Пароль (в реальном проекте нужно хешировать!)
    private String password;

    @Column(nullable = false)
    private String address;  // Адрес доставки


    @Enumerated(EnumType.STRING) //Храним enum как строку в БД (например, "ADMIN" вместо 0)
    @Column(nullable = false)
    private Role role;   // Роль пользователя (ADMIN, USER, etc.)

//    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)  // Связь "один ко многим" с заказами
//    private List<Order> order;   // Список заказов пользователя

    @ManyToMany(mappedBy = "users")
    private Set<Order> orders;
    // Список заказов пользователя




    public User (){

    }

    // Доп. конструктор для удобства
    public User(String fullName, String email, String password, String address, Role role) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.address = address;
        this.role = role;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPassword() {
        return password;
    }

    public String getAddress() {
        return address;
    }

    public Role getRole() {
        return role;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
