package com.mypack.placement.model;

import com.mypack.placement.enums.CompanyStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="companies")
public class Company {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(name="name")
    private String name;

    @NotBlank
    @Email
    @Column(name="email",unique = true,nullable = false)
    private String email;

    @Column(name="description")
    private String description;

    @Column(name="website")
    private String website;

    @NotBlank
    @Column(name="industry")
    private String industry;

    @NotBlank
    @Column(name="headquarters")
    private String headquarters;

    @NotBlank
    @Column(name="contactperson")
    private String contactPerson;

    @NotBlank
    @Column(name = "phone")
    private String phone;

    @NotNull
    @Column(name="status")
    @Enumerated(EnumType.STRING)
    private CompanyStatus status=CompanyStatus.PENDING;

    @Column(name="active",nullable = false)
    private boolean active=true;



    @Column(name="created_at",nullable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "company")
    private List<Drive> drives=new ArrayList<Drive>();

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
    public Company() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(String headquarters) {
        this.headquarters = headquarters;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public CompanyStatus getStatus() {
        return status;
    }

    public void setStatus(CompanyStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<Drive> getDrives() {
        return drives;
    }

     public void addDrive(Drive drive){
        this.drives.add(drive);
        drive.setCompany(this);
     }

    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDateTime.now();
    }
}
