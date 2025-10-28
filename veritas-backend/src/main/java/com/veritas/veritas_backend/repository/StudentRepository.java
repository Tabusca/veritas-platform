package com.veritas.veritas_backend.repository;

import com.veritas.veritas_backend.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    // La fel, Spring generează automat toate operațiile CRUD.
}