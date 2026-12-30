package com.mypack.placement.repository;

import com.mypack.placement.model.Drive;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriveRepository extends JpaRepository<Drive, Integer> {
}