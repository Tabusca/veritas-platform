package com.veritas.veritas_backend.service;

import com.veritas.veritas_backend.dto.EnrollmentResponse;
import com.veritas.veritas_backend.model.*;
import com.veritas.veritas_backend.repository.CourseRepository;
import com.veritas.veritas_backend.repository.EnrollmentRepository;
import com.veritas.veritas_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private UserRepository userRepository;

    // --- Acțiune Student ---
    public EnrollmentResponse enrollStudentInCourse(Integer courseId) {
        // Ia studentul din contextul de securitate (din token)
        User student = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setStatus(EnrollmentStatus.PENDING);

        Enrollment saved = enrollmentRepository.save(enrollment);
        return new EnrollmentResponse(saved);
    }

    // --- Acțiuni Profesor ---
    public List<EnrollmentResponse> getPendingEnrollments() {
        return enrollmentRepository.findByStatus(EnrollmentStatus.PENDING).stream()
                .map(EnrollmentResponse::new)
                .collect(Collectors.toList());
    }

    public EnrollmentResponse approveEnrollment(Integer enrollmentId) {
        Enrollment e = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        e.setStatus(EnrollmentStatus.APPROVED);
        return new EnrollmentResponse(enrollmentRepository.save(e));
    }

    public EnrollmentResponse rejectEnrollment(Integer enrollmentId) {
        Enrollment e = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        e.setStatus(EnrollmentStatus.REJECTED);
        return new EnrollmentResponse(enrollmentRepository.save(e));
    }
}