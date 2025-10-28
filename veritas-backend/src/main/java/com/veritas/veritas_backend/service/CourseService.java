package com.veritas.veritas_backend.service;

import com.veritas.veritas_backend.model.Course;
import com.veritas.veritas_backend.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Marchează clasa ca un "Service" (componentă de logică)
public class CourseService {

    // Dependency Injection: Spring "injectează" automat o instanță
    // a CourseRepository aici
    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Integer id) {
        // findById returnează un "Optional", așa că folosim .orElse(null)
        // pentru a returna null dacă nu e găsit
        return courseRepository.findById(id).orElse(null);
    }

    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }

    public Course updateCourse(Integer id, Course courseDetails) {
        Course existingCourse = courseRepository.findById(id).orElse(null);
        if (existingCourse != null) {
            existingCourse.setTitle(courseDetails.getTitle());
            existingCourse.setDescription(courseDetails.getDescription());
            existingCourse.setProfessorName(courseDetails.getProfessorName());
            return courseRepository.save(existingCourse);
        }
        return null; // Sau aruncă o excepție
    }

    public void deleteCourse(Integer id) {
        courseRepository.deleteById(id);
    }
}