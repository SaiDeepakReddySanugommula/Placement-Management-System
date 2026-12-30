package com.mypack.placement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name="placement_officers")
public class PlacementOfficer {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    Integer id;
    @NotBlank
    @Column(name="name",nullable = false)
    String name;
    @NotBlank
    @Column(name="phone",unique = true,nullable = false)
    String phone;
    @Email
    @NotBlank
    @Column(name="email",unique = true,nullable = false)
    String email;

    @NotBlank
    @Column(name="password",nullable = false)
    String password;


    @Column(name="active",nullable = false)
    boolean active=true;

    @Column(name="created_at",nullable = false)
    LocalDateTime createdAt;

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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public PlacementOfficer() {
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
