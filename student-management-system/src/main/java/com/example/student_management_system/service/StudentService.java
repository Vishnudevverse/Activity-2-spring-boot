package com.example.student_management_system.service;

import com.example.student_management_system.entity.Student;
import com.example.student_management_system.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired // Automatically injects an instance of StudentRepository
    private StudentRepository studentRepository;

    // CREATE
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    // READ (All)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // READ (by ID)
    public Optional<Student> getStudentById(Integer id) {
        return studentRepository.findById(id);
    }

    // UPDATE
    public Student updateStudent(Integer id, Student studentDetails) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        student.setName(studentDetails.getName());
        student.setDepartment(studentDetails.getDepartment());
        student.setEmail(studentDetails.getEmail());

        return studentRepository.save(student);
    }

    // DELETE
    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }
}