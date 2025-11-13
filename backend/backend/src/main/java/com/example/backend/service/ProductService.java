package com.example.backend.service;

import com.example.backend.model.Product;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class ProductService {

    private final List<Product> products = List.of(
            new Product(1, "Apple iPhone", 999.99),
            new Product(2, "Samsung Galaxy", 899.99),
            new Product(3, "Google Pixel", 799.99),
            new Product(4, "OnePlus Nord", 499.99)
    );

    // Return all products (Flux)
    public Flux<Product> getAllProducts() {
        return Flux.fromIterable(products);
    }

    // Return single product (Mono)
    public Mono<Product> getProductById(int id) {
        return Mono.justOrEmpty(
                products.stream()
                        .filter(p -> p.getId() == id)
                        .findFirst()
        );
    }
}
