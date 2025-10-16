package com.example.appdev.hudaroct13.repository;

import com.example.appdev.hudaroct13.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Example custom query methods (Spring Data JPA generates them automatically)
    List<Student> findByLastname(String lastname);
    List<Student> findByProgram(String program);
}
