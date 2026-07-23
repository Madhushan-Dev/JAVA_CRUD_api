package com.DTO.Manual_DTO.controller;

import com.DTO.Manual_DTO.entity.Student;
import com.DTO.Manual_DTO.repository.Student_repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private Student_repo student_repo;

    @PostMapping("/addStudent")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student response=student_repo.save(student);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/getStudent")
    public List<Student> getAllStudent(){
        List<Student> stdList=student_repo.findAll();
        return stdList;
    }

}
