package com.veritas.veritas_backend.controller;

import com.veritas.veritas_backend.dto.SubmissionRequest;
import com.veritas.veritas_backend.model.Submission;
import com.veritas.veritas_backend.service.SubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    @Autowired
    private SubmissionService submissionService;

    // POST http://localhost:8080/api/submissions
    // Body: { "courseId": 1, "studentId": 1, "contentText": "Textul temei..." }
    @PostMapping
    public Submission createSubmission(@RequestBody SubmissionRequest request) {
        return submissionService.createSubmission(
                request.getCourseId(),
                request.getStudentId(),
                request.getContentText()
        );
    }

    // GET http://localhost:8080/api/submissions/course/1
    @GetMapping("/course/{courseId}")
    public List<Submission> getSubmissionsByCourse(@PathVariable Integer courseId) {
        return submissionService.getSubmissionsByCourse(courseId);
    }

    // GET http://localhost:8080/api/submissions/student/1
    @GetMapping("/student/{studentId}")
    public List<Submission> getSubmissionsByStudent(@PathVariable Integer studentId) {
        return submissionService.getSubmissionsByStudent(studentId);
    }

    // GET http://localhost:8080/api/submissions/flagged?score=80
    @GetMapping("/flagged")
    public List<Submission> getFlaggedSubmissions(@RequestParam(defaultValue = "80") int score) {
        return submissionService.getFlaggedSubmissions(score);
    }

    // PATCH http://localhost:8080/api/submissions/1/grade
    // Body: { "grade": 10 }
    @PatchMapping("/{id}/grade")
    public Submission gradeSubmission(@PathVariable Integer id, @RequestBody Map<String, Integer> payload) {
        Integer grade = payload.get("grade");
        return submissionService.gradeSubmission(id, grade);
    }
}