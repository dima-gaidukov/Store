package com.example.online_store.service;

import com.example.online_store.model.Product;
import com.example.online_store.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import java.util.List;

// @Service - ключевая аннотация. Она говорит Spring, что это компонент бизнес-логики.
// Spring создаст экземпляр этого класса и будет управлять им.

@Transactional
@Service
public class ProductService {

    // Сервису для работы нужен репозиторий. Мы его "запрашиваем".

    private final ProductRepository productRepository;

    // Это называется "Внедрение зависимости через конструктор" (Constructor Injection).
    // Spring видит эту аннотацию и автоматически "внедряет" (передает) сюда
    // готовый к работе объект ProductRepository.

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /*
     * Метод для поиска товара по его ID.
     * Здесь мы добавляем логику обработки случая, когда товар не найден.
     */

    public Product findProductById (Long id) {
        return productRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Товар с ID " + id + " не найден"));
    }

    /*
     * Метод для получения списка всех товаров.
     * Сейчас он просто вызывает репозиторий, но в будущем здесь может быть логика
     * для постраничного вывода или сложной фильтрации.
     */

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    /*
     * Метод для сохранения нового товара или обновления существующего.
     * Здесь идеально место для бизнес-проверок (валидации).
     */
    @Transactional
    public Product saveProduct(Product product){
        // Пример бизнес-логики: не даем сохранить товар с отрицательной ценой.

        if(product.getPrice() <= 0){
            throw new IllegalArgumentException("Цена товара не может быть отрицательной");
        }
        // Если все проверки прошли, сохраняем товар через репозиторий.
        return productRepository.save(product);
    }

    /*
     * Метод для удаления товара по ID.
     */

    @Transactional
    public void deleteProductById (Long id) {
        // Сначала проверяем, существует ли такой товар, чтобы не получить ошибку

        if (!productRepository.existsById(id)) {
            throw new EntityNotFoundException("Невозможно удалить. Товар с ID " + id + " не найден.");
        }
        productRepository.deleteById(id);
    }

}
