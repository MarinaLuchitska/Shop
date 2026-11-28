package com.example.demo.service;

import com.example.demo.entity.RolesHasUsers;
import com.example.demo.entity.User;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.RolesHasUsersRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.HashSet;

@Service
@RequiredArgsConstructor
public class UserService implements ReactiveUserDetailsService {

    private final UserRepository userRepository;
    private final RolesHasUsersRepository rolesHasUsersRepository;
    private final RoleRepository roleRepository;

    public Flux<GrantedAuthority> getAuthorities(Long userId) {
        return rolesHasUsersRepository.findRoleIdsByUserId(userId)
                .flatMap(roleId -> roleRepository.findById(roleId))
                .map(role -> role).cast(GrantedAuthority.class);
    }

    @Override
    public Mono<UserDetails> findByUsername(String username) {
        return userRepository.findByUsername(username)
                .flatMap(user ->
                        getAuthorities(user.getId())
                                .collectList()
                                .map(authorities -> {
                                    user.setAuthorities(new HashSet<>(authorities));
                                    return user;
                                })
                );
    }

    // Реєстрація нового користувача з роллю ROLE_User
    public Mono<Boolean> register(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            return Mono.just(false);
        }
        return userRepository.findByUsername(username)
                .map(existing -> false)
                .switchIfEmpty(Mono.defer(() ->
                        userRepository.save(new User(null, username, password))
                                .flatMap(saved -> roleRepository.findByName("ROLE_User")
                                        .flatMap(role -> rolesHasUsersRepository.save(
                                                new RolesHasUsers(null, role.getId(), saved.getId()))))
                                .thenReturn(true)
                ));
    }
}