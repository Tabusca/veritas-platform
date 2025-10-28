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
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    @Column(name = "content_text")
    private String contentText;

    @Column(name = "submission_date")
    private LocalDateTime submissionDate;

    @Column(name = "ai_detection_score")
    private Integer aiDetectionScore;

    @Column(name = "grade")
    private Integer grade;
}