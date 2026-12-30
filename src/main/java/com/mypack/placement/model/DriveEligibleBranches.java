package com.mypack.placement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="drive_eligible_branches")
public class DriveEligibleBranches {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    int branchId;

    String branchName;
    @NotNull
    @ManyToOne(fetch = FetchType.EAGER,optional=true)
    @JoinColumn(name="drive_id")
    Drive drive;

}
