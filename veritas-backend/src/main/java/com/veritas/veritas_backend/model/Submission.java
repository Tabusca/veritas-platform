package com.veritas.veritas_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "Submission")
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // --- Relațiile ---
    // O Temă aparține UNUI Curs
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    // O Temă aparține UNUI Student
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    // --- Restul coloanelor ---
    @Column(name = "content_text")
    private String contentText;

    @Column(name = "submission_date")
    private LocalDateTime submissionDate;

    // Folosesc Integer (obiect) in loc de int (primitiv)
    // pentru a permite valori NULL
    @Column(name = "ai_detection_score")
    private Integer aiDetectionScore;

    @Column(name = "grade")
    private Integer grade;
}