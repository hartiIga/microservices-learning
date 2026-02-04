package com.example.student;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<StudentEntity> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<StudentEntity> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public StudentEntity addStudent(StudentEntity student) {
        if (isStudentExistsByEmail(student.getEmail())) {
            return null;
        }
        return studentRepository.save(student);
    }

    public StudentEntity updateStudent(Long id, StudentEntity student) {
        return studentRepository.findById(id)
                .map(studentToUpdate -> {
                    studentToUpdate.setName(student.getName());
                    studentToUpdate.setEmail(student.getEmail());
                    return studentRepository.save(studentToUpdate);
                })
                .orElse(null);
    }

    public Long deleteStudent(Long id) {
        Optional<StudentEntity> studentToDelete = getStudentById(id);

        if (studentToDelete.isEmpty()) {
            return null;
        }

        studentRepository.deleteById(id);

        return id;
    }

    public Optional<StudentEntity> findStudentByEmail(String email) {
        return studentRepository.findStudentByEmail(email);
    }

    public boolean isStudentExistsByEmail(String email) {
        return studentRepository.findStudentByEmail(email).isPresent();
    }

}
