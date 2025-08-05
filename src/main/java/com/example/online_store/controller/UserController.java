package com.example.online_store.controller;

import com.example.online_store.model.User;
import com.example.online_store.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import java.util.List;


// 1. Помечаем класс как REST-контроллер
// 2. Задаем базовый путь для всех эндпоинтов

@RestController                     // Помечаем класс как REST-контроллер (обрабатывает HTTP-запросы)
@RequestMapping("/api/users")       // Базовый путь для всех эндпоинтов
@RequiredArgsConstructor            // Lombok: создает конструктор для инъекции зависимостей
public class UserController {

    // 3. Внедряем сервис через автосвязывание

    @Autowired
    private final UserService userService;   // Инжектим сервис для бизнес-логики

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }



    // Создание пользователя (POST /api/users)

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User savedUser = userService.createUser(user);  // Делегируем сохранение сервису
        return ResponseEntity.ok(savedUser);           // Возвращаем HTTP 200 с телом
    }

    // Получение пользователя по ID (GET /api/users/{id})

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);  // Получаем пользователя через сервис
        return ResponseEntity.ok(user);
    }

    // Обновление пользователя (PUT /api/users/{id})

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable Long id,
            @RequestBody User updatedUser
    ) {
        User user = userService.updateUser(id, updatedUser);  // Обновляем через сервис
        return ResponseEntity.ok(user);
    }

    // Удаление пользователя (DELETE /api/users/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);  // Удаляем через сервис
        return ResponseEntity.noContent().build();  // HTTP 204 (No Content)
    }

}
