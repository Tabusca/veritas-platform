package com.veritas.veritas_backend.repository;

import com.veritas.veritas_backend.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // O adnotare bună, deși opțională dacă extinde JpaRepository
public interface CourseRepository extends JpaRepository<Course, Integer> {
    // JpaRepository<TipulModelului, TipulId-ului>
    // Spring generează automat: save(), findById(), findAll(), delete() etc.
}