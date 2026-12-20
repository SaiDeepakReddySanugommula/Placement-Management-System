package com.mypack.placement.repository;

import com.mypack.placement.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Integer> {
    List<Student> findByBranch(String branch);
    List<Student> findByCgpaGreaterThanEqual(double cgpa);
    List<Student> findByNameContainingIgnoreCase(String name);
    @Query("SELECT s FROM Student s WHERE s.branch=:branch")
    List<Student> findStudentsByBranch(@Param("branch") String branch);

    @Query("SELECT s FROM Student s WHERE s.cgpa>= :cgpa")
    List<Student> findStudentsByCgpaGreaterThanEqual(@Param("cgpa")double cgpa);
    @Query("SELECT s FROM Student s WHERE s.branch=:branch AND s.cgpa>=:cgpa")
    List<Student> findStudentsByBranchAndByCgpaGreaterThanEqual(@Param("branch")String branch,@Param("cgpa")double cgpa);

    Page<Student> findAll(Pageable pageable);

    @Query("""
               SELECT s FROM Student s 
               WHERE (:branch IS NULL OR s.branch= :branch)
               AND (:cgpa IS NULL OR s.cgpa>=:cgpa)   
             """)
    Page<Student> filterStudents(
            @Param("branch")String branch,
            @Param("cgpa") Double cgpa,
            Pageable pageable
    );

}
