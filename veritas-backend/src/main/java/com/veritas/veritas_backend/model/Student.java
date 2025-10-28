package com.veritas.veritas_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    // Mapare de la student_group (SQL) la studentGroup (Java)
    @Column(name = "student_group")
    private String studentGroup;
}