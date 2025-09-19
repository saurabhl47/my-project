package com.example.placement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "skills")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "skill_seq")
    @SequenceGenerator(name = "skill_seq", sequenceName = "SKILLS_SEQ", allocationSize = 1)
    private Long id;

    private String name;

    private int rating; // ⭐ Rating 1–5

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    public Skill() {}

    public Skill(String name, int rating, Student student) {
        this.name = name;
        this.rating = rating;
        this.student = student;
    }

    // --- Getters & Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
