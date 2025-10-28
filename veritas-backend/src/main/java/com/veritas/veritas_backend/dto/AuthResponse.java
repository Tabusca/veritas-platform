package com.veritas.veritas_backend.dto;

import com.veritas.veritas_backend.model.Role;
import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private Integer userId;
    private String name;
    private String email;
    private Role role;
}