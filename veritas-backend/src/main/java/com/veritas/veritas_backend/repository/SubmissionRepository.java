package com.veritas.veritas_backend.repository;

import com.veritas.veritas_backend.model.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Integer> {

    // --- Cerința 1: Custom Query ---
    // Găsește temele "suspecte" (flagged) cu un scor AI peste o limită
    // Folosim JPQL (Java Persistence Query Language), care seamănă cu SQL
    @Query("SELECT s FROM Submission s WHERE s.aiDetectionScore > :score")
    List<Submission> findFlaggedSubmissions(@Param("score") int score);

    // --- Cerința 2: Custom Query ---
    // Găsește toate temele pentru un anumit curs
    // Spring Data JPA e suficient de deștept să creeze query-ul doar
    // din numele metodei (Derived Query Method)
    List<Submission> findAllByCourseId(Integer courseId);

    // Metodă derivată: găsește toate temele trimise de un anumit student
    List<Submission> findAllByStudentId(Integer studentId);

}