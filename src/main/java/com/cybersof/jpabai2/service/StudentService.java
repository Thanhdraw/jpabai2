package com.cybersof.jpabai2.service;

import com.cybersof.jpabai2.dto.request.CreateStudentRequest;
import com.cybersof.jpabai2.dto.request.UpdateStudentResponse;
import com.cybersof.jpabai2.dto.response.StudentResponse;
import com.cybersof.jpabai2.entity.Student;
import com.cybersof.jpabai2.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;


    public List<StudentResponse> findAll() {
        List<Student> students = studentRepository.findAll();
//        students.forEach(student -> {
//            StudentResponse studentResponse = new StudentResponse();
//            studentResponse.setId(student.getId());
//            studentResponse.setName(student.getName());
//            studentResponse.setEmail(student.getEmail());
//            studentResponse.setMajor(student.getMajor());
//            studentResponse.setStartDate(student.getStartDate());
//            studentResponse.setUpdateDate(student.getUpdateDate());
//            studentResponses.add(studentResponse);
//        });
        return students.stream().map(student -> {
            StudentResponse studentResponse = new StudentResponse();
            studentResponse.setId(student.getId());
            studentResponse.setName(student.getName());
            studentResponse.setEmail(student.getEmail());
            studentResponse.setMajor(student.getMajor());
            studentResponse.setStartDate(student.getStartDate());
            studentResponse.setUpdateDate(student.getUpdateDate());
            return studentResponse;
        }).toList();

    }

    public StudentResponse findById(int id) {
        Student student = studentRepository.findById(id).
                orElseThrow(() -> new RuntimeException("Not found student"));

        StudentResponse studentResponse = new StudentResponse();
        studentResponse.setId(student.getId());
        studentResponse.setName(student.getName());
        studentResponse.setEmail(student.getEmail());
        studentResponse.setMajor(student.getMajor());
        studentResponse.setStartDate(student.getStartDate());
        studentResponse.setUpdateDate(student.getUpdateDate());
        return studentResponse;
    }

    public StudentResponse createStudent(CreateStudentRequest request) {
        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setMajor(request.getMajor());
        student.setStartDate(request.getStartDate());
        student.setUpdateDate(request.getUpdateDate());
        studentRepository.save(student);
        StudentResponse studentResponse = new StudentResponse();
        studentResponse.setId(student.getId());
        studentResponse.setName(student.getName());
        studentResponse.setEmail(student.getEmail());
        studentResponse.setMajor(student.getMajor());
        studentResponse.setStartDate(student.getStartDate());
        studentResponse.setUpdateDate(student.getUpdateDate());
        return studentResponse;
    }

    public StudentResponse updateStudentById(int id, UpdateStudentResponse updateStudentResponse) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found student"));
        student.setName(updateStudentResponse.getName());
        student.setEmail(updateStudentResponse.getEmail());
        student.setMajor(updateStudentResponse.getMajor());
        StudentResponse studentResponse = new StudentResponse();
        studentResponse.setId(student.getId());
        studentResponse.setName(student.getName());
        studentResponse.setEmail(student.getEmail());
        studentResponse.setMajor(student.getMajor());
        studentResponse.setStartDate(student.getStartDate());
        studentResponse.setUpdateDate(student.getUpdateDate());
        return studentResponse;
    }


    public void deleteStudentById(int id) {
        studentRepository.deleteById(id);
    }
}
