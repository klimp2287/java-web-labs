package com.example.weblab3.service;

import com.example.weblab3.dto.LoginRequest;
import com.example.weblab3.dto.RegisterRequest;
import com.example.weblab3.dto.TokenResponse;
import com.example.weblab3.entity.User;
import com.example.weblab3.repository.UserRepository;
import com.example.weblab3.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager,
                       JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public void register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Такой пользователь уже есть");
        }
        User user = new User();
        user.setUsername(request.username());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setRole("USER");
        userRepository.save(user);
    }

    public TokenResponse login(LoginRequest request) {
        // Проверка имени и пароля (при ошибке - BadCredentialsException)
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(), request.password()));

        String authority = auth.getAuthorities().iterator().next()
                .getAuthority();
        String role = authority.replace("ROLE_", "");
        return new TokenResponse(jwtService.createToken(auth.getName(), role));
    }

    // Создает администратора при запуске приложения
    public void createAdminIfAbsent() {
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPasswordHash(passwordEncoder.encode("admin12345"));
            admin.setRole("ADMIN");
            userRepository.save(admin);
        }
    }
}