package com.example.user.domain.ports.in;

import com.example.user.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserServicePort {
    User createUser(User user);
    Optional<User> getUserById(Long id);
    List<User> getAllUsers();
    Optional<User> getUserByUsername(String username);
}
