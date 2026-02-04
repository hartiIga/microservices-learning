package com.example.course;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.course.client.StudentClient;

@RestController
@RequestMapping({ "/course", "/course/" })
public class CourseController {

    private final StudentClient studentClient;

    public CourseController(StudentClient studentClient) {
        this.studentClient = studentClient;
    }

    @GetMapping
    public ResponseEntity<String> getAllCourses() {

        return ResponseEntity.ok("course service here");
    }

    @GetMapping("/students")
    public ResponseEntity<String> getAllStudents() {
        return ResponseEntity.ok(studentClient.getAllStudents());
    }
}
