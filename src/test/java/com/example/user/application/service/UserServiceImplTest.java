package com.example.user.application.service;

import com.example.user.domain.model.User;
import com.example.user.domain.ports.out.UserRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    private UserRepositoryPort repository;
    private UserServiceImpl service;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(UserRepositoryPort.class);
        service = new UserServiceImpl(repository);
    }

    @Test
    void createAndFind() {
        User u = new User(null, "Alice", "asdadsa", "admin");
        User saved = new User(1L, "Alice", "asdadsa", "admin");

        when(repository.save(any(User.class))).thenReturn(saved);
        when(repository.findById(1L)).thenReturn(Optional.of(saved));
        when(repository.findAll()).thenReturn(List.of(saved));

        User result = service.createUser(u);
        assertNotNull(result.getId());
        assertEquals("Alice", result.getUsername());

        Optional<User> byId = service.getUserById(1L);
        assertTrue(byId.isPresent());

        List<User> all = service.getAllUsers();
        assertEquals(1, all.size());

        verify(repository, times(1)).save(any(User.class));
    }
}