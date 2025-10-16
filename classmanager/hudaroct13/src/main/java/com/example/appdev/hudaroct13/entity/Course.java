package com.example.appdev.hudaroct13.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private int units;

    @ManyToOne
    @JoinColumn(name = "teacher_id") // each course handled by 1 teacher
    private Teacher teacher;

    @ManyToMany(mappedBy = "courses")
    private List<Student> students;

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getUnits() { return units; }
    public void setUnits(int units) { this.units = units; }

    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }

    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
}
