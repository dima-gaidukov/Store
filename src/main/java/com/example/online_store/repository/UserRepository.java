package com.example.online_store.repository;

import com.example.online_store.model.Product;
import com.example.online_store.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

import java.util.List;

/*
 * Репозиторий для работы с пользователями в базе данных.
 * Наследует JpaRepository, предоставляя стандартные CRUD-операции.
 */


@Repository // Аннотация Spring, отмечающая интерфейс как репозиторий
public interface UserRepository extends JpaRepository<User, Long> {


    /*
     * Находит пользователя по email (уникальное поле)
     * @param email email пользователя
     * @return Optional с пользователем, если найден
     */

    Optional<User> findById(Long id);

    Optional<User> findByEmail(String email);


    /*
     * Проверяет существование пользователя с заданным email
     * @param email email для проверки
     * @return true, если пользователь существует
     */


    boolean existsByEmail(String email);
}
