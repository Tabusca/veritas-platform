package com.veritas.veritas_backend.dto;

import com.veritas.veritas_backend.model.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private String studentGroup;
    private Role role; // STUDENT sau PROFESSOR
}