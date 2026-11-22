package com.example.demo.service;

import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;

    public Flux<Customer> getAll() {
        return repository.findAll();
    }

    public Mono<Customer> getById(Long id) {
        return repository.findById(id);
    }

    public Flux<Customer> getBlacklist() {
        return repository.findByBlacklistedTrue();
    }

    public Mono<Customer> create(Customer customer) {
        customer.setId(null);
        return repository.save(customer);
    }

    public Mono<Customer> update(Long id, Customer customer) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setFirstName(customer.getFirstName());
                    existing.setLastName(customer.getLastName());
                    existing.setEmail(customer.getEmail());
                    existing.setPhone(customer.getPhone());
                    return repository.save(existing);
                });
    }

    public Mono<Customer> setBlacklisted(Long id, boolean value) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setBlacklisted(value);
                    return repository.save(existing);
                });
    }

    public Mono<Void> delete(Long id) {
        return repository.deleteById(id);
    }
}