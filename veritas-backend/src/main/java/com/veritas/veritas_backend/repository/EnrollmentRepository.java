package com.veritas.veritas_backend.repository;

import com.veritas.veritas_backend.model.Enrollment;
import com.veritas.veritas_backend.model.EnrollmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {
    List<Enrollment> findByStatus(EnrollmentStatus status);
}