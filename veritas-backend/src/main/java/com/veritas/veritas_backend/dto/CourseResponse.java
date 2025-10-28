package com.veritas.veritas_backend.dto;

import com.veritas.veritas_backend.model.Course;
import lombok.Data;

// DTO folosit pentru a TRIMITE datele cursului către frontend
@Data
public class CourseResponse {
    private Integer id;
    private String title;
    private String description;
    private String professorName;

    // Constructor care transformă Entitatea în DTO
    public CourseResponse(Course course) {
        this.id = course.getId();
        this.title = course.getTitle();
        this.description = course.getDescription();
        if (course.getProfessor() != null) {
            this.professorName = course.getProfessor().getName();
        } else {
            this.professorName = "Nespecificat";
        }
    }
}