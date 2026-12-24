
package com.healthinsurance.service;

import org.springframework.stereotype.Service;

import com.healthinsurance.dto.LoginRequest;
import com.healthinsurance.dto.LoginResponse;
import com.healthinsurance.entity.User;
import com.healthinsurance.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordService passwordService;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
                       PasswordService passwordService,
                       JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordService = passwordService;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                    new RuntimeException("Invalid email or password"));

        if (!user.isActive()) {
            throw new RuntimeException("Account is inactive");
        }

        if (!passwordService.matchesPassword(
                request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail());

        return new LoginResponse(
                user.getUserId(),
                user.getEmail(),
                user.getRole(),
                token
        );
    }
}
