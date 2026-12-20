package com.mypack.placement.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;

public class CgpaUpdateRequest {
    @DecimalMin("0.0")
    @DecimalMax("10.0")
    double cgpa;

    public CgpaUpdateRequest() {
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }
}
