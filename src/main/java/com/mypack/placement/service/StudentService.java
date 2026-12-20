package com.mypack.placement.service;

import com.mypack.placement.dto.CgpaUpdateRequest;
import com.mypack.placement.dto.StudentRequest;
import com.mypack.placement.dto.StudentResponse;
import com.mypack.placement.exception.StudentNotFoundException;
import com.mypack.placement.model.Student;
import com.mypack.placement.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository=studentRepository;
    }

    private StudentResponse convertToResponse(Student s){
        StudentResponse response = new StudentResponse();
        response.setId(s.getId());
        response.setName(s.getName());
        response.setBranch(s.getBranch());
        response.setEmail(s.getEmail());
        response.setCgpa(s.getCgpa());
        return response;
    }
    public StudentResponse getStudentById(int id) {
        Student s=studentRepository.findById(id).orElseThrow(()->new StudentNotFoundException(id));

        return convertToResponse(s);
    }

    public StudentResponse addStudent(StudentRequest studentRequest) {

        Student student = new Student();
        student.setName(studentRequest.getName());
        student.setBranch(studentRequest.getBranch());
        student.setEmail(studentRequest.getEmail());
        student.setCgpa(0.0);

        Student savedStudent = studentRepository.save(student);
        return convertToResponse(savedStudent);
    }
    public StudentResponse updateStudentCgpa(int id, CgpaUpdateRequest request) {
        Student s=studentRepository.findById(id).
                orElseThrow(()->new StudentNotFoundException(id));
        // lambda operator bcoz if u write new Excpetion() directly it executes instantly creating unnecessary exception objects , waste fo memory
        s.setCgpa(request.getCgpa());
        Student updatedStudent =studentRepository.save(s);
        return convertToResponse(updatedStudent);
    }

    public void deleteStudent(int id) {
       if(!studentRepository.existsById(id)){
           throw new StudentNotFoundException(id);
       }
       studentRepository.deleteById(id);
    }

    public List<StudentResponse> getStudentsByBranch(String branch){
        List <Student> students=studentRepository.findByBranch(branch);
        List <StudentResponse> list=new ArrayList<>();
        for(Student s:students){
            list.add(convertToResponse(s));
        }
        return list;
    }
    public List<StudentResponse> findByNameContainingIgnoreCase(String name){
        List <Student> students=studentRepository.findByNameContainingIgnoreCase(name);
        List <StudentResponse> list=new ArrayList<>();
        for(Student s:students){
            list.add(convertToResponse(s));
        }
        return list;
    }
    public List<StudentResponse> findByCgpaGreaterThan(double cgpa){
        List<Student> students=studentRepository.findByCgpaGreaterThanEqual(cgpa);
        List <StudentResponse> list=new ArrayList<>();
        for(Student s:students){
            list.add(convertToResponse(s));
        }
        return list;
    }
    public List<StudentResponse> getStudentsByBranchAndCgpa(String branch, double cgpa) {
        List<Student> students =
                studentRepository.findStudentsByBranchAndByCgpaGreaterThanEqual(branch, cgpa);

        List<StudentResponse> list = new ArrayList<>();

        for (Student s : students) {
            list.add(convertToResponse(s));
        }

        return list;
    }

    public Page<StudentResponse> getStudents(Pageable pageable){
        Page<Student> students =studentRepository.findAll(pageable);
        return students.map(s->convertToResponse(s));
    }
    public Page<StudentResponse> filterStudents(String branch,Double cgpa,
                                                Pageable pageable){
        Page<Student> students=studentRepository.filterStudents(branch, cgpa, pageable);
        return students.map((s)->convertToResponse(s));
    }

}
