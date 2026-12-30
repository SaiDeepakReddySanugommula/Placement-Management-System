package com.mypack.placement.service;

import com.mypack.placement.dto.CgpaUpdateRequest;
import com.mypack.placement.dto.StudentRequest;
import com.mypack.placement.dto.StudentResponse;
import com.mypack.placement.exception.StudentNotFoundException;
import com.mypack.placement.model.Student;
import com.mypack.placement.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository=studentRepository;
    }

    private StudentResponse convertToResponse(Student s) {
        StudentResponse response = new StudentResponse();

        response.setId(s.getId());
        response.setName(s.getName());
        response.setBranch(s.getBranch());
        response.setEmail(s.getEmail());
        response.setRollNumber(s.getRollNumber());
        response.setCgpa(s.getCgpa());
        response.setCgpaVerified(s.isCgpaVerified());
        response.setActiveBacklogs(s.getActiveBacklogs());
        response.setGraduationYear(s.getGraduationYear());
        response.setPhone(s.getPhone());
        response.setResumeUrl(s.getResumeUrl());
        response.setCreatedAt(s.getCreatedAt());
        response.setActive(s.isActive());

        return response;
    }
    public StudentResponse getStudentById(int id) {
        Student s=studentRepository.findById(id).orElseThrow(()->new StudentNotFoundException(id));

        return convertToResponse(s);
    }
    @Transactional
    public StudentResponse addStudent(StudentRequest studentRequest) {

        Student student = new Student();
        student.setName(studentRequest.getName());
        student.setBranch(studentRequest.getBranch());
        student.setEmail(studentRequest.getEmail());
        student.setRollNumber(studentRequest.getRollNumber());
        student.setActive(true);
        student.setActiveBacklogs(studentRequest.getActiveBacklogs());
        student.setCreatedAt(LocalDateTime.now());
        student.setGraduationYear(studentRequest.getGraduationYear());
        student.setPhone(studentRequest.getPhone());
        student.setResumeUrl(studentRequest.getResumeUrl());

        Student savedStudent = studentRepository.save(student);
        return convertToResponse(savedStudent);
    }

    @Transactional
    public StudentResponse updateStudentCgpa(int id, CgpaUpdateRequest request) {
        Student s=studentRepository.findById(id).
                orElseThrow(()->new StudentNotFoundException(id));
        // lambda operator bcoz if u write new Excpetion() directly it executes instantly creating unnecessary exception objects , waste fo memory
        s.setCgpa(request.getCgpa());
        s.setCgpaVerified(true);
        return convertToResponse(s);
    }

    @Transactional
    public void deleteStudent(int id) {
       if(!studentRepository.existsById(id)){
           throw new StudentNotFoundException(id);
       }
       studentRepository.deleteById(id);
    }


    public Page<StudentResponse> filterStudents(String name,String branch,Double cgpa,
                                                Pageable pageable){
        Page<Student> students=studentRepository.filterStudents(name,branch, cgpa, pageable);
        return students.map((s)->convertToResponse(s));
    }

}
