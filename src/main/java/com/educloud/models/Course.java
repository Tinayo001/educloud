package com.educloud.model;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String courseName;

    @Column(nullable = false)
    private String materialName;

    @Column(nullable = false)
    private String professorName;

    public Course() {}

    public Course(String courseName, String materialName, String professorName) {
        this.courseName = courseName;
        this.materialName = materialName;
        this.professorName = professorName;
    }

    public Long getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getProfessorName() {
        return professorName;
    }

    public void setProfessorName(String professorName) {
        this.professorName = professorName;
    }

    @Override
    public String toString() {
        return "Course: " + courseName +
                ", Material: " + materialName +
                ", Professor: " + professorName;
    }
}




