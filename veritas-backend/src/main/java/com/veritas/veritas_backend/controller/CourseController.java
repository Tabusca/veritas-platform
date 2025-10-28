package com.veritas.veritas_backend.controller;

import com.veritas.veritas_backend.model.Course;
import com.veritas.veritas_backend.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses") // Baza URL pentru toate endpoint-urile de curs
public class CourseController {

    @Autowired
    private CourseService courseService;

    // GET http://localhost:8080/api/courses
    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    // GET http://localhost:8080/api/courses/1
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Integer id) {
        return courseService.getCourseById(id);
    }

    // POST http://localhost:8080/api/courses
    // Body: { "title": "Nume Curs", ... }
    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        return courseService.createCourse(course);
    }

    // PUT http://localhost:8080/api/courses/1
    // Body: { "title": "Nume Nou", ... }
    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Integer id, @RequestBody Course courseDetails) {
        return courseService.updateCourse(id, courseDetails);
    }

    // DELETE http://localhost:8080/api/courses/1
    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Integer id) {
        courseService.deleteCourse(id);
    }
}