package com.veritas.veritas_backend.service;

import com.veritas.veritas_backend.model.Course;
import com.veritas.veritas_backend.model.Student;
import com.veritas.veritas_backend.model.Submission;
import com.veritas.veritas_backend.repository.CourseRepository;
import com.veritas.veritas_backend.repository.StudentRepository;
import com.veritas.veritas_backend.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionRepository submissionRepository;

    // Avem nevoie și de celelalte repo-uri pentru a valida ID-urile
    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;

    // --- Logica de business pentru creare ---
    public Submission createSubmission(Integer courseId, Integer studentId, String contentText) {
        // 1. Caută entitățile reale după ID
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

        // 2. Creează obiectul Submission nou
        Submission newSubmission = new Submission();
        newSubmission.setCourse(course);
        newSubmission.setStudent(student);
        newSubmission.setContentText(contentText);
        newSubmission.setSubmissionDate(LocalDateTime.now());
        // aiDetectionScore și grade sunt lăsate null by default

        // 3. Salvează și returnează
        return submissionRepository.save(newSubmission);
    }

    public Submission getSubmissionById(Integer id) {
        return submissionRepository.findById(id).orElse(null);
    }

    // --- Logica pentru Custom Queries ---

    public List<Submission> getSubmissionsByCourse(Integer courseId) {
        return submissionRepository.findAllByCourseId(courseId);
    }

    public List<Submission> getSubmissionsByStudent(Integer studentId) {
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