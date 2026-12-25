package com.mypack.placement.model;

import jakarta.persistence.*;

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
    @Column(name="email",length=100,unique = true)
    private String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    @Column(name="cgpa")
    private Double cgpa;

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
