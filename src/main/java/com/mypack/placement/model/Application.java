package com.mypack.placement.model;

import com.mypack.placement.enums.ApplicationStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
//////////////
@Table(
    name="applications",
    uniqueConstraints = {
            @UniqueConstraint(
                    columnNames = {"student_id","drive_id"}
            )
    }
)
public class Application {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name="student_id", nullable=false)
    private Student student;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name="drive_id",nullable=false)
    private Drive drive;

    @NotNull
    @Column(name="applied_at",nullable=false)
    private LocalDateTime appliedAt;

    @Column(name="resume_url")
    private String resumeUrl;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name="application_status",nullable=false)
    private ApplicationStatus status=ApplicationStatus.APPLIED;

    @Column(name="remarks")
    private String remarks;

    @NotNull
    @Column(name="last_updated_at",nullable=false)
    private LocalDateTime lastUpdatedAt;

    @PrePersist
    public void prePersist() {
        appliedAt = LocalDateTime.now();
        lastUpdatedAt = appliedAt;
    }
    @PreUpdate
    public void preUpdate() {
        lastUpdatedAt = LocalDateTime.now();
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Drive getDrive() {
        return drive;
    }

    public void setDrive(Drive drive) {
        this.drive = drive;
    }

    public LocalDateTime getAppliedAt() {
        return appliedAt;
    }

    public void setAppliedAt(LocalDateTime appliedAt) {
        this.appliedAt = appliedAt;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    public void setLastUpdatedAt(LocalDateTime lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Application() {

    }
}
