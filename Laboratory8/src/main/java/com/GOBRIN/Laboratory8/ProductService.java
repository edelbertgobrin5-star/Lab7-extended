package com.GOBRIN.Laboratory8;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final Map<Long, Product> productRepository = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public ProductService() {
        List<Product> sampleProducts = List.of(
                new Product(1L, "MacBook Pro", 1999.99),
                new Product(2L, "Wireless Mouse", 49.99),
                new Product(3L, "Mechanical Keyboard", 129.99)
        );

        sampleProducts.forEach(p -> productRepository.put(p.id(), p));
        idCounter.set(4L);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(productRepository.values());
    }

    public Optional<Product> getProductById(Long id) {
        return Optional.ofNullable(productRepository.get(id));
    }

    public Product createProduct(Product product) {
        Long newId = idCounter.getAndIncrement();
        Product newProduct = new Product(newId, product.name(), product.price());
        productRepository.put(newId, newProduct);
        return newProduct;
    }

    public Optional<Product> updateProduct(Long id, Product productDetails) {
        if (!productRepository.containsKey(id)) {
            return Optional.empty();
        }
        Product updated = new Product(id, productDetails.name(), productDetails.price());
        productRepository.put(id, updated);
        return Optional.of(updated);
    }

    public boolean deleteProduct(Long id) {
        return productRepository.remove(id) != null;
    }
}
