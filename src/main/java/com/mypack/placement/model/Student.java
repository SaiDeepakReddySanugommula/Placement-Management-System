package com.mypack.placement.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="students")

public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name="name",nullable=false ,length=100)
    private String name;
    @Column(name="branch",length =50)
    private String branch;
    @Column(name="email",length=100,unique = true,nullable = false)
    private String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    @Column(name="cgpa")
    private Double cgpa;
    @Column(name="roll_number",unique = true,nullable = false)
    private String rollNumber;
    @Column(name="active_backlogs")
    private Integer activeBacklogs;
    @Column(name="graduation_year")
    private Integer graduationYear;
    @Column(name="phone",unique = true,nullable = true)
    private String phone;
    @Column(name="resume_url")
    private String resumeUrl;
    @Column(name="created_at")
    private LocalDateTime createdAt;
    @Column(name="active", nullable=false)
    private boolean active;
    @Column(name = "cgpa_verified", nullable = false)
    private boolean cgpaVerified = false;

    public boolean isCgpaVerified() {
        return cgpaVerified;
    }

    public void setCgpaVerified(boolean cgpaVerified) {
        this.cgpaVerified = cgpaVerified;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public Integer getActiveBacklogs() {
        return activeBacklogs;
    }

    public void setActiveBacklogs(Integer activeBacklogs) {
        this.activeBacklogs = activeBacklogs;
    }

    public Integer getGraduationYear() {
        return graduationYear;
    }

    public void setGraduationYear(Integer graduationYear) {
        this.graduationYear = graduationYear;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isActive() {
        return active;
    }


    public void setActive(boolean active) {
        this.active = active;
    }

    public Student() {
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setCgpa(Double cgpa) {
        this.cgpa = cgpa;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public Double getCgpa() {
        return cgpa;
    }

    public Student(int id, String name, String branch, String email, Double cgpa) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.email = email;
        this.cgpa = cgpa;
    }
}
