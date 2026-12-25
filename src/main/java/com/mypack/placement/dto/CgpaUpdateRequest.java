package com.mypack.placement.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public class CgpaUpdateRequest {
    @DecimalMin("0.0")
    @DecimalMax("10.0")
    @NotNull
    Double cgpa;

    public CgpaUpdateRequest() {

    }

    public Double getCgpa() {
        return cgpa;
    }

    public void setCgpa(Double cgpa) {
        this.cgpa = cgpa;
    }
}
