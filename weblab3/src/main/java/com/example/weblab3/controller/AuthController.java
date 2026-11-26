package com.example.weblab3.controller;

import com.example.weblab3.dto.LoginRequest;
import com.example.weblab3.dto.MessageResponse;
import com.example.weblab3.dto.RegisterRequest;
import com.example.weblab3.dto.TokenResponse;
import com.example.weblab3.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public MessageResponse register(
            @Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        return new MessageResponse("Пользователь создан");
    }

    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}