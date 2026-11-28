package com.example.demo.controller;

import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Controller
@RequiredArgsConstructor
public class RegistrationController {

    private final UserService userService;

    @GetMapping("/registration")
    public Mono<String> registrationPage() {
        return Mono.just("registration");
    }

    @PostMapping("/registration")
    public Mono<String> register(ServerWebExchange exchange) {
        return exchange.getFormData()
                .flatMap(form -> userService.register(
                        form.getFirst("username"),
                        form.getFirst("password")))
                .map(ok -> ok ? "redirect:/login" : "redirect:/registration");
    }
}