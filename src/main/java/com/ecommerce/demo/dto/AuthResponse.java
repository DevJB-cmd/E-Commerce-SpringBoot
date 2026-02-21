package com.ecommerce.demo.dto;

import com.ecommerce.demo.entity.User;

public class AuthResponse {
    public String token;
    public User user;

    public AuthResponse() {}
    public AuthResponse(String token, User user){
        this.token = token;
        this.user = user;
    }
}