package com.example.online_store.service;
import java.util.Optional;
import com.example.online_store.model.Product;
import com.example.online_store.model.User;
import com.example.online_store.repository.ProductRepository;
import com.example.online_store.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.List;

// @Service - ключевая аннотация. Она говорит Spring, что это компонент бизнес-логики.
// Spring создаст экземпляр этого класса и будет управлять им.

@Transactional  // Все методы выполняются в транзакции (на уровне сервиса)
@Service  // Помечаем класс как Spring-сервис (бизнес-логика)
@RequiredArgsConstructor     // Lombok: автоматически создаст конструктор для инъекции зависимостей
public class UserService {


    private final UserRepository userRepository;  // Инжектим репозиторий для работы с БД

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Создание пользователя

    public User createUser(User user){
        return userRepository.save(user);  // Сохраняем пользователя в БД
    }

    // Получение пользователя по ID

    public User getUserById(Long id) {
        return userRepository.findById(id)  // Ищем пользователя
                .orElseThrow(() -> new RuntimeException("User not found"));  // Если не найден — исключение
    }

//    public User getUserByEmail(String email){
//        return userRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//    }

    // Обновление данных пользователя

    public User updateUser(Long id, User updatedUser) {
        User existingUser = getUserById(id);        // Проверяем, что пользователь существует
        existingUser.setFullName(updatedUser.getFullName());     // Обновляем имя (пример поля)
        // Можно добавить другие поля (email, password и т.д.)
        existingUser.setPassword(updatedUser.getPassword());
        existingUser.setAddress(updatedUser.getAddress());
        existingUser.setRole(updatedUser.getRole());

        return userRepository.save(existingUser);  // Сохраняем обновлённые данные
    }

    // Удаление пользователя

    public void deleteUser(Long id) {
        userRepository.deleteById(id);  // Удаляем пользователя из БД
    }



}
