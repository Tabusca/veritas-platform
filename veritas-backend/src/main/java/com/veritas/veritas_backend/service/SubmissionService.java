package com.veritas.veritas_backend.service;

import com.veritas.veritas_backend.model.Course;
import com.veritas.veritas_backend.model.Submission;
import com.veritas.veritas_backend.model.User; // Importă User în loc de Student
import com.veritas.veritas_backend.repository.CourseRepository;
import com.veritas.veritas_backend.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder; // Importă Security
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private CourseRepository courseRepository;

    // Am șters StudentRepository, nu mai este necesar

    // --- Logica de business pentru creare ---
    public Submission createSubmission(Integer courseId, String contentText) {
        // 1. Ia studentul din token-ul de securitate
        User student = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));

        // 2. Creează obiectul Submission nou
        Submission newSubmission = new Submission();
        newSubmission.setCourse(course);
        newSubmission.setStudent(student); // Setează studentul autentificat
        newSubmission.setContentText(contentText);
        newSubmission.setSubmissionDate(LocalDateTime.now());

        return submissionRepository.save(newSubmission);
    }

    public Submission getSubmissionById(Integer id) {
        return submissionRepository.findById(id).orElse(null);
    }

    // --- Logica pentru Custom Queries ---

    public List<Submission> getSubmissionsByCourse(Integer courseId) {
        return submissionRepository.findAllByCourseId(courseId);
    }

    // --- Această metodă este PENTRU STUDENȚI ("Notele Mele") ---
    public List<Submission> getSubmissionsByStudent() {
        // Ia studentul din token
        User student = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return submissionRepository.findAllByStudentId(student.getId());
    }

    // Adaugă această metodă nouă pentru profesori
    public List<Submission> getSubmissionsByStudentId(Integer studentId) {
        return submissionRepository.findAllByStudentId(studentId);
    }

    public List<Submission> getFlaggedSubmissions(int scoreLimit) {
        return submissionRepository.findFlaggedSubmissions(scoreLimit);
    }

    // --- Logica pentru notare (Desktop App) ---
    public Submission gradeSubmission(Integer submissionId, int grade) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found with id: " + submissionId));

        submission.setGrade(grade);
        return submissionRepository.save(submission);
    }
}