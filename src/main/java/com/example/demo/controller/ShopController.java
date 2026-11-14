package com.example.demo.controller;

import com.example.demo.entity.Customer;
import com.example.demo.entity.Order;
import com.example.demo.entity.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.LocalDate;

@RestController
public class ShopController {

    private final Flux<Customer> customers = Flux.just(
            new Customer(1L, "Олена", "Коваль", "olena@mail.com", "0671112233", false),
            new Customer(2L, "Ігор", "Бондар", "igor@mail.com", "0504445566", true),
            new Customer(3L, "Марія", "Ткач", "maria@mail.com", "0937778899", false)
    );

    @GetMapping("/products")
    public Flux<Product> getProducts() {
        return Flux.just(
                new Product(1L, "Ноутбук", "15.6 дюйма, 16 ГБ RAM", 32000, 5, 1L),
                new Product(2L, "Навушники", "Бездротові", 2500, 20, 2L),
                new Product(3L, "Мишка", "Оптична", 600, 50, 2L)
        );
    }

    @GetMapping("/orders")
    public Flux<Order> getOrders() {
        return Flux.just(
                new Order(1L, 1L, LocalDate.of(2026, 11, 10), 34500, "PAID"),
                new Order(2L, 2L, LocalDate.of(2026, 11, 12), 2500, "NEW")
        );
    }

    @GetMapping("/customers")
    public Flux<Customer> getCustomers() {
        return customers;
    }

    @GetMapping("/blacklist")
    public Flux<Customer> getBlacklist() {
        return customers.filter(Customer::isBlacklisted);
    }
}