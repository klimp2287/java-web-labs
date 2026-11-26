package com.example.weblab3.controller;

import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ProfileController {

    // Открыт для всех
    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of("message", "Этот адрес открыт для всех");
    }

    // Показывает, что лежит в контексте безопасности
    @GetMapping("/me")
    public Map<String, String> me() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();
        return Map.of(
                "name", auth.getName(),
                "authorities", auth.getAuthorities().toString(),
                "authenticationClass", auth.getClass().getSimpleName());
    }

    // Только для администраторов
    @GetMapping("/admin/hello")
    public Map<String, String> adminHello() {
        return Map.of("message", "Здравствуйте, администратор!");
    }


    // Задание 9.1
    @GetMapping("/secret")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, String> getSecretData() {
        return Map.of("message", "Секретные данные");
    }
}