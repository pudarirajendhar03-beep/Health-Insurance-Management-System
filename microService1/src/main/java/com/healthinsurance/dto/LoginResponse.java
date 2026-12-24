package com.healthinsurance.dto;

import com.healthinsurance.enums.UserRole;

public class LoginResponse {

    private Long userId;
    private String email;
    private UserRole role;
    private String token;

    public LoginResponse(Long userId, String email,
                         UserRole role, String token) {
        this.userId = userId;
        this.email = email;
        this.role = role;
        this.token = token;
    }

    public Long getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public UserRole getRole() {
        return role;
    }

    public String getToken() {
        return token;
    }
}