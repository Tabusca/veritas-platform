package com.veritas.veritas_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String description;

    // Mapare de la professor_name (SQL) la professorName (Java)
    @Column(name = "professor_name")
    private String professorName;
}