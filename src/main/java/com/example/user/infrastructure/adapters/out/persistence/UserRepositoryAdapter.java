package com.example.user.infrastructure.adapters.out.persistence;

import com.example.user.domain.model.User;
import com.example.user.domain.ports.out.UserRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final JpaUserRepository jpaRepository;

    public UserRepositoryAdapter(JpaUserRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public User save(User user) {
        JpaUserEntity entity = toEntity(user);
        JpaUserEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<User> findAll() {
        return jpaRepository.findAll().stream().map(this::toDomain).collect(Collectors.toList());
    }

    private User toDomain(JpaUserEntity e) {
        return new User(e.getId(), e.getUsername(), e.getPassword(), e.getRole());
    }

    private JpaUserEntity toEntity(User u) {
        return new JpaUserEntity(u.getId(), u.getUsername(), u.getPassword(), u.getRole());
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return jpaRepository.findByUsername(username).map(this::toDomain);
    }
}
