package com.bai2.service;

import com.bai2.dto.*;
import com.bai2.entity.User;
import com.bai2.repository.UserRepository;
import com.bai2.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public String register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email đã tồn tại";
        }

        User user = User.builder().phone(request.getPhone()).email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword())).role("ROLE_USER")
                .build();

        userRepository.save(user);

        return "Đăng ký thành công";
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request
                .getEmail(), request.getPassword()));

        String accessToken = jwtService.generateAccessToken(request.getEmail());

        String refreshToken = jwtService.generateRefreshToken(request.getEmail());

        return new AuthResponse(accessToken, refreshToken, "Login successful");
    }
}