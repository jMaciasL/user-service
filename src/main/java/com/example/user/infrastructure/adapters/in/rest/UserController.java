package com.example.user.infrastructure.adapters.in.rest;

import com.example.user.domain.model.User;
import com.example.user.domain.ports.in.UserServicePort;
import com.example.user.shared.dto.UserDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserServicePort userService;

    public UserController(UserServicePort userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserDTO> create(@Valid @RequestBody UserDTO dto) {
        User domain = new User(null, dto.getUsername(), dto.getPassword(), dto.getRole());
        User saved = userService.createUser(domain);
        UserDTO out = new UserDTO(saved.getId(), saved.getUsername(), saved.getPassword(), saved.getRole());
        return ResponseEntity.created(URI.create("/users/" + out.getId())).body(out);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(u -> ResponseEntity.ok(new UserDTO(u.getId(), u.getUsername(), u.getPassword(), u.getRole())))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<UserDTO> getAll() {
        return userService.getAllUsers().stream()
                .map(u -> new UserDTO(u.getId(), u.getUsername(), u.getPassword(), u.getRole()))
                .collect(Collectors.toList());
    }
}
