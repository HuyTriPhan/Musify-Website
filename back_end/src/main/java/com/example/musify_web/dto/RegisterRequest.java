package com.example.musify_web.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
}
