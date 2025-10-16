package com.example.appdev.hudaroct13.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstname;
    private String lastname;
    private String program;
    private int yearlevel;

    @ManyToMany
    @JoinTable(
            name = "student_course", // Join table
            joinColumns = @JoinColumn(name = "student_id"), // FK to Student
            inverseJoinColumns = @JoinColumn(name = "course_id") // FK to Course
    )
    private List<Course> courses;

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    public int getYearlevel() { return yearlevel; }
    public void setYearlevel(int yearlevel) { this.yearlevel = yearlevel; }

    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
}
