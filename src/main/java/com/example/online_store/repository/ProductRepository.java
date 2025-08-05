package com.example.online_store.repository;

import com.example.online_store.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Всё! Базовые CRUD-операции (создание, чтение, обновление, удаление) уже готовы.
    // Мы можем добавить свои собственные методы, просто описав их по правилам.
    // Spring сам поймёт, какой SQL-запрос нужно сгенерировать.

    // Пример 1: Найти все товары по их названию
    List<Product> findByName(String productName);

    // Пример 2: Найти все товары, цена которых выше указанной
    List<Product> findByPrice(Double price);



}
