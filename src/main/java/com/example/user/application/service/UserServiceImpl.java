package com.example.user.application.service;

import com.example.user.domain.model.User;
import com.example.user.domain.ports.in.UserServicePort;
import com.example.user.domain.ports.out.UserRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserServicePort {

    private final UserRepositoryPort repository;

    public UserServiceImpl(UserRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public User createUser(User user) {
        return repository.save(user);
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    @Override
    public Optional<User> getUserByUsername(String username) {
        return repository.findByUsername(username);
    }
}
