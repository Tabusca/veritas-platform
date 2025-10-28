package com.veritas.veritas_backend.dto;

import com.veritas.veritas_backend.model.Enrollment;
import lombok.Data;

@Data
public class EnrollmentResponse {
    private Integer enrollmentId;
    private String studentName;
    private String courseTitle;
    private String status;

    // --- THIS CONSTRUCTOR IS PROBABLY MISSING ---
    // You must add this manually. Lombok (@Data) does not create it.
    public EnrollmentResponse(Enrollment e) {
        this.enrollmentId = e.getId();
        this.studentName = e.getStudent().getName();
        this.courseTitle = e.getCourse().getTitle();
        this.status = e.getStatus().name();
    }
}