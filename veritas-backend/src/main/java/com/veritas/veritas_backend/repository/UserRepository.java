package com.veritas.veritas_backend.repository;

import com.veritas.veritas_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    // Metodă necesară pentru Spring Security
    Optional<User> findByEmail(String email);
}