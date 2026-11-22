package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public Flux<Product> getAll() {
        return repository.findAll();
    }

    public Mono<Product> getById(Long id) {
        return repository.findById(id);
    }

    public Flux<Product> getByCategory(Long categoryId) {
        return repository.findByCategoryId(categoryId);
    }

    public Mono<Product> create(Product product) {
        product.setId(null);
        return repository.save(product);
    }

    public Mono<Product> update(Long id, Product product) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setName(product.getName());
                    existing.setDescription(product.getDescription());
                    existing.setPrice(product.getPrice());
                    existing.setQuantity(product.getQuantity());
                    existing.setCategoryId(product.getCategoryId());
                    return repository.save(existing);
                });
    }

    public Mono<Void> delete(Long id) {
        return repository.deleteById(id);
    }
}