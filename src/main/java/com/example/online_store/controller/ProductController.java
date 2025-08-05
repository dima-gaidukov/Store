package com.example.online_store.controller;

import com.example.online_store.model.Product;
import com.example.online_store.repository.ProductRepository;
import com.example.online_store.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


// 1. Помечаем класс как REST-контроллер
// 2. Задаем базовый путь для всех эндпоинтов

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor  // Lombok: автоматически создает конструктор для final-полей
public class ProductController {

    // 3. Внедряем сервис через автосвязывание


    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    private final ProductRepository productRepository;




    // Создание продукта (POST)
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product savedProduct = productRepository.save(product);
        return ResponseEntity.ok(savedProduct);
    }

    // Получение всех продуктов (GET)
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> products = productRepository.findAll();
        return ResponseEntity.ok(products);
    }

    // Поиск продукта по ID (GET /api/products/{id})
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productRepository.findById(id)
                .map(ResponseEntity::ok)  // Если найден → HTTP 200
                .orElse(ResponseEntity.notFound().build());  // Если нет → HTTP 404
    }

    // Удаление продукта (DELETE /api/products/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return ResponseEntity.noContent().build();  // HTTP 204 (Успешное удаление)
        }
        return ResponseEntity.notFound().build();  // HTTP 404 (Не найден)
    }


}
