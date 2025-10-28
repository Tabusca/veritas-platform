package com.veritas.veritas_backend.dto;

import lombok.Data;

// DTO folosit pentru a primi date la crearea unui curs
@Data
public class CourseRequest {
    private String title;
    private String description;
}