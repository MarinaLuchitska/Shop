package com.example.demo.service;

import com.example.demo.entity.Category;
import com.example.demo.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repository;

    public Flux<Category> getAll() {
        return repository.findAll();
    }

    public Mono<Category> getById(Long id) {
        return repository.findById(id);
    }

    public Mono<Category> create(Category category) {
        category.setId(null);
        return repository.save(category);
    }

    public Mono<Category> update(Long id, Category category) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setName(category.getName());
                    existing.setDescription(category.getDescription());
                    return repository.save(existing);
                });
    }

    public Mono<Void> delete(Long id) {
        return repository.deleteById(id);
    }
}