package com.example.appdev.hudaroct13.service;

import com.example.appdev.hudaroct13.entity.Student;
import com.example.appdev.hudaroct13.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    //  Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    //  Get a student by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    //  Add or update a student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    //  Delete a student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
