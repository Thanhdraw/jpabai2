package com.cybersof.jpabai2.controller;


import com.cybersof.jpabai2.dto.request.CreateStudentRequest;
import com.cybersof.jpabai2.dto.request.UpdateStudentResponse;
import com.cybersof.jpabai2.dto.response.StudentResponse;
import com.cybersof.jpabai2.entity.Student;
import com.cybersof.jpabai2.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents() {
        return ResponseEntity.ok(studentService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable int id) {
        return ResponseEntity.ok(studentService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudentById(@PathVariable int id, @RequestBody UpdateStudentResponse updateStudentResponse) {
        return ResponseEntity.ok(studentService.updateStudentById(id, updateStudentResponse));
    }

    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(@RequestBody CreateStudentRequest student) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(student));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudentById(@PathVariable int id) {
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

}
