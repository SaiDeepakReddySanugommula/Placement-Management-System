package com.mypack.placement.controller;


import com.mypack.placement.dto.CgpaUpdateRequest;
import com.mypack.placement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;
import com.mypack.placement.dto.StudentRequest;
import com.mypack.placement.dto.StudentResponse;

@RestController
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }


    @GetMapping("/students/{id}")
    public StudentResponse getStudentById(@PathVariable int id){
        return service.getStudentById(id);
    }
    @GetMapping("/students")
    public Page<StudentResponse> filterStudents(
            @RequestParam(required = false)String name,
            @RequestParam(required=false)String branch,
            @RequestParam(required = false)Double cgpa,
            @RequestParam(defaultValue = "0")int page,
            @RequestParam(defaultValue = "5")int size,
            @RequestParam(defaultValue = "cgpa" )String sortBy){

        if (!(sortBy.equals("id") || sortBy.equals("name") ||
                sortBy.equals("branch") || sortBy.equals("cgpa"))) {
            throw new IllegalArgumentException("Invalid sort field");
        }
        if (page < 0) {
            throw new IllegalArgumentException("Page cannot be negative");
        }

        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException("Size must be between 1 and 100");
        }

        Pageable pageable= PageRequest.of(page,size, Sort.by(sortBy).descending());
        return service.filterStudents(name,branch,cgpa,pageable);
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


    @DeleteMapping("/students/{id}")
    public void deleteStudent(@PathVariable int id){
        service.deleteStudent(id);
    }
}
