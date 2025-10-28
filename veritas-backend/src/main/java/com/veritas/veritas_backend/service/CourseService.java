package com.veritas.veritas_backend.service;

import com.veritas.veritas_backend.dto.CourseRequest;
import com.veritas.veritas_backend.dto.CourseResponse;
import com.veritas.veritas_backend.model.Course;
import com.veritas.veritas_backend.model.User;
import com.veritas.veritas_backend.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // Metoda returnează acum o listă de DTO-uri
    public List<CourseResponse> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(CourseResponse::new) // Transformă fiecare Curs în CourseResponse
                .collect(Collectors.toList());
    }

    // Metoda returnează acum un DTO
    public CourseResponse getCourseById(Integer id) {
        Course course = courseRepository.findById(id).orElse(null);
        return (course != null) ? new CourseResponse(course) : null;
    }

    // Metoda de creare a fost modificată
    public CourseResponse createCourse(CourseRequest courseRequest) {
        // 1. Ia profesorul care este logat (din token)
        User professor = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        // 2. Creează entitatea Curs
        Course course = new Course();
        course.setTitle(courseRequest.getTitle());
        course.setDescription(courseRequest.getDescription());
        course.setProfessor(professor); // Setează proprietarul cursului

        // 3. Salvează în baza de date
        Course savedCourse = courseRepository.save(course);

        // 4. Returnează DTO-ul de răspuns
        return new CourseResponse(savedCourse);
    }

    // Poți adăuga 'updateCourse' și 'deleteCourse' similar
}