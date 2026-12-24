
package com.healthinsurance.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.healthinsurance.dto.LoginRequest;
import com.healthinsurance.dto.LoginResponse;
import com.healthinsurance.service.AuthService;
import com.healthinsurance.service.JwtService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService,
                          JwtService jwtService) {

        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse response = authService.login(request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/validate")
    public ResponseEntity<String> validateToken(
            @RequestHeader(value = "Authorization", required = false)
            String authorization) {

        try {
            if (authorization == null ||
                    !authorization.startsWith("Bearer ")) {

                return ResponseEntity.status(401)
                        .body("Missing or invalid Authorization header");
            }

            String token = authorization.substring(7);

            String email = jwtService.extractEmail(token);

            return ResponseEntity.ok(
                    "Token Valid! User: " + email);

        } catch (io.jsonwebtoken.JwtException |
                 IllegalArgumentException e) {

            return ResponseEntity.status(401)
                    .body("Invalid or expired token");
        }
    }
}
