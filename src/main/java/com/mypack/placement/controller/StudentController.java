package com.mypack.placement.controller;


import com.mypack.placement.dto.CgpaUpdateRequest;
import com.mypack.placement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;
import com.mypack.placement.dto.StudentRequest;
import com.mypack.placement.dto.StudentResponse;

import java.util.List;

@RestController
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/branch/{branch}")
    public List<StudentResponse> getStudentsByBranch(@PathVariable String branch){
        return service.getStudentsByBranch(branch);
    }

    @GetMapping("/students/{id}")
    public StudentResponse getStudentById(@PathVariable int id){
        return service.getStudentById(id);
    }
    @GetMapping("/students")
    public Page<StudentResponse> filterStudents(
            @RequestParam(required=false)String branch,
            @RequestParam(required = false)Double cgpa,
            @RequestParam(defaultValue = "0")int page,
            @RequestParam(defaultValue = "5")int size,
            @RequestParam(defaultValue = "cgpa" )String sortBy){
        Pageable pageable= PageRequest.of(page,size, Sort.by(sortBy).descending());
        return service.filterStudents(branch,cgpa,pageable);
    }

    @PostMapping("/students")
    public StudentResponse addStudent(@Valid  @RequestBody StudentRequest request){
        return service.addStudent(request);
    }

    @PutMapping("/students/{id}/cgpa")
    public StudentResponse updateStudentCgpa(
            @PathVariable int id,
            @Valid @RequestBody CgpaUpdateRequest request) {
        return service.updateStudentCgpa(id, request);
    }
    @GetMapping("/students/cgpa/{cgpa}")
    public List<StudentResponse> findByCgpaGreaterThan(@PathVariable double cgpa){
        return service.findByCgpaGreaterThan(cgpa);
    }
    @GetMapping("/students/name/{name}")
    public List<StudentResponse> findByNameContainingIgnoreCase(@PathVariable String name){
        return service.findByNameContainingIgnoreCase(name);
    }


    @GetMapping("/students/filter")
    public List<StudentResponse> getStudentsByBranchAndCgpa(
            @RequestParam String branch,
            @RequestParam double cgpa) {

        return service.getStudentsByBranchAndCgpa(branch, cgpa);
    }

    @DeleteMapping("/students/{id}")
    public void deleteStudent(@PathVariable int id){
        service.deleteStudent(id);
    }
}
