package com.example.musify_web.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
    private String portal;
}
