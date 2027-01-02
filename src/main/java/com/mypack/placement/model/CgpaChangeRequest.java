package com.mypack.placement.model;

import com.mypack.placement.enums.CgpaRequestStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name="cgpa_change_requests")
public class CgpaChangeRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @NotNull
    @JoinColumn(name="student_id",nullable=false)
    Student student;


    @DecimalMin("0.0")
    @DecimalMax("10.0")
    @NotNull
    @Column(name="requested_cgpa",nullable = false)
    Double requestedCgpa;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name="cgpa_request_status",nullable=false)
    CgpaRequestStatus status=CgpaRequestStatus.PENDING;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="reviewed_officer_id")
    PlacementOfficer reviewedOfficer;

    @Column(name="created_at",nullable=false)
    LocalDateTime createdAt;
    @Column(name="reviewed_at")
    LocalDateTime reviewedAt;

    @Column(name="remarks")
    String remarks;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Double getRequestedCgpa() {
        return requestedCgpa;
    }

    public void setRequestedCgpa(Double requestedCgpa) {
        this.requestedCgpa = requestedCgpa;
    }

    public CgpaRequestStatus getStatus() {
        return status;
    }

    public void setStatus(CgpaRequestStatus status) {
        this.status = status;
    }

    public PlacementOfficer getReviewedOfficer() {
        return reviewedOfficer;
    }

    public void setReviewedOfficer(PlacementOfficer reviewedOfficer) {
        this.reviewedOfficer = reviewedOfficer;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(LocalDateTime reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public CgpaChangeRequest() {
    }
    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }

}
