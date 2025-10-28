package com.veritas.veritas_backend.controller;

import com.veritas.veritas_backend.dto.EnrollmentResponse;
import com.veritas.veritas_backend.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    // --- Endpoint-uri Profesor ---
    // Doar cei cu rolul PROFESSOR pot accesa
    @GetMapping("/pending")
    @PreAuthorize("hasRole('PROFESSOR')")
    public List<EnrollmentResponse> getPendingEnrollments() {
        return enrollmentService.getPendingEnrollments();
    }

    @PostMapping("/{id}/approve")
    @PreAuthorize("hasRole('PROFESSOR')")
    public EnrollmentResponse approveEnrollment(@PathVariable Integer id) {
        return enrollmentService.approveEnrollment(id);
    }

    @PostMapping("/{id}/reject")
    @PreAuthorize("hasRole('PROFESSOR')")
    public EnrollmentResponse rejectEnrollment(@PathVariable Integer id) {
        return enrollmentService.rejectEnrollment(id);
    }

    // --- Endpoint Student ---
    // Doar cei cu rolul STUDENT pot accesa
    @PostMapping("/course/{courseId}")
    @PreAuthorize("hasRole('STUDENT')")
    public EnrollmentResponse enrollInCourse(@PathVariable Integer courseId) {
        return enrollmentService.enrollStudentInCourse(courseId);
    }
}