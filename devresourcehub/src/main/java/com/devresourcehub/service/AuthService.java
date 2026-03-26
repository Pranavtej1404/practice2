// OWNED BY TEAM MEMBER A – DO NOT MODIFY
package com.devresourcehub.service;

import com.devresourcehub.config.JwtConfig;
import com.devresourcehub.dto.JwtResponse;
import com.devresourcehub.dto.LoginRequest;
import com.devresourcehub.dto.RegisterRequest;
import com.devresourcehub.entity.User;
import com.devresourcehub.mapper.AuthMapper;
import com.devresourcehub.repository.UserRepository;
import com.devresourcehub.util.JwtUtil;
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
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final AuthMapper authMapper;
    private final JwtConfig jwtConfig;

    public JwtResponse register(RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = authMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);

        String jwtToken = jwtUtil.generateToken(user);
        return JwtResponse.builder()
                .token(jwtToken)
                .expiresIn(jwtConfig.getExpiration())
                .build();
    }

    public JwtResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsernameOrEmail(),
                        request.getPassword()));

        User user = userRepository.findByUsernameOrEmail(request.getUsernameOrEmail(), request.getUsernameOrEmail())
                .orElseThrow();

        String jwtToken = jwtUtil.generateToken(user);
        return JwtResponse.builder()
                .token(jwtToken)
                .expiresIn(jwtConfig.getExpiration())
                .build();
    }
}
