package com.example.user.infrastructure.adapters.in.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.user.application.service.AuthService;
import com.example.user.domain.model.User;
import com.example.user.shared.dto.LoginRequest;
import com.example.user.shared.dto.LoginResponse;
import com.example.user.shared.dto.UserDTO;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody UserDTO u) {
        return ResponseEntity.ok(authService.register(u.getUsername(), u.getPassword(), u.getRole()));
    }
}
