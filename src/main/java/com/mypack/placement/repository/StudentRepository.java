package com.mypack.placement.repository;

import com.mypack.placement.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.data.domain.Pageable;

public interface StudentRepository extends JpaRepository<Student,Integer> {
    @Query(value = """
        SELECT * FROM students
        WHERE (:branch IS NULL OR branch = :branch)
        AND (CAST(:name AS TEXT) IS NULL OR
             LOWER(name) LIKE LOWER(CONCAT('%', CAST(:name AS TEXT), '%')))
        AND (:cgpa IS NULL OR cgpa >= :cgpa)
        """,
            countQuery = """
        SELECT COUNT(*) FROM students
        WHERE (:branch IS NULL OR branch = :branch)
        AND (CAST(:name AS TEXT) IS NULL OR
             LOWER(name) LIKE LOWER(CONCAT('%', CAST(:name AS TEXT), '%')))
        AND (:cgpa IS NULL OR cgpa >= :cgpa)
        """,
            nativeQuery = true)
    Page<Student> filterStudents(
            @Param("name")String name,
            @Param("branch")String branch,
            @Param("cgpa") Double cgpa,
            Pageable pageable
    );

}
