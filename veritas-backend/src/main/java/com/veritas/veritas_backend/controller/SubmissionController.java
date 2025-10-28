package com.veritas.veritas_backend.controller;

import com.veritas.veritas_backend.dto.SubmissionRequest;
import com.veritas.veritas_backend.model.Submission;
import com.veritas.veritas_backend.service.SubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    @Autowired
    private SubmissionService submissionService;

    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public Submission createSubmission(@RequestBody SubmissionRequest request) {
        return submissionService.createSubmission(
                request.getCourseId(),
                request.getContentText()
        );
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('STUDENT')")
    public List<Submission> getMySubmissions() {
        return submissionService.getSubmissionsByStudent();
    }

    @GetMapping("/student/{studentId}")
    @PreAuthorize("hasRole('PROFESSOR')")
    public List<Submission> getSubmissionsByStudent(@PathVariable Integer studentId) {
        return submissionService.getSubmissionsByStudentId(studentId);
    }

    @GetMapping("/course/{courseId}")
    @PreAuthorize("hasRole('PROFESSOR')")
    public List<Submission> getSubmissionsByCourse(@PathVariable Integer courseId) {
        return submissionService.getSubmissionsByCourse(courseId);
    }

    @GetMapping("/flagged")
    @PreAuthorize("hasRole('PROFESSOR')")
    public List<Submission> getFlaggedSubmissions(@RequestParam(defaultValue = "80") int score) {
        return submissionService.getFlaggedSubmissions(score);
    }

    @PatchMapping("/{id}/grade")
    @PreAuthorize("hasRole('PROFESSOR')")
    public Submission gradeSubmission(@PathVariable Integer id, @RequestBody Map<String, Integer> payload) {
        Integer grade = payload.get("grade");
        return submissionService.gradeSubmission(id, grade);
    }
}