package com.example.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final StudentRepository studentRepository;

    public DataSeeder(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        studentRepository.save(new StudentEntity("Alice", "alice@example.com"));
        studentRepository.save(new StudentEntity("Bob", "bob@example.com"));
        studentRepository.save(new StudentEntity("Charlie", "charlie@example.com"));
        studentRepository.save(new StudentEntity("David", "david@example.com"));
        studentRepository.save(new StudentEntity("Eve", "eve@example.com"));
    }
}
