package com.veritas.veritas_backend.controller;

import com.veritas.veritas_backend.dto.CourseRequest;
import com.veritas.veritas_backend.dto.CourseResponse;
import com.veritas.veritas_backend.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // Oricine e autentificat poate vedea cursurile
    @GetMapping
    public List<CourseResponse> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public CourseResponse getCourseById(@PathVariable Integer id) {
        return courseService.getCourseById(id);
    }

    // Doar PROFESORII pot crea cursuri noi
    @PostMapping
    @PreAuthorize("hasRole('PROFESSOR')")
    public CourseResponse createCourse(@RequestBody CourseRequest courseRequest) {
        return courseService.createCourse(courseRequest);
    }

    // Am șters 'update' și 'delete' deocamdată,
    // dar ar trebui securizate la fel (@PreAuthorize)
}