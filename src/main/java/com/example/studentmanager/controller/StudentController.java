package com.example.studentmanager.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentmanager.model.Student;

@RestController
@RequestMapping("/api")

public class StudentController {

    @GetMapping("/student")
    public Student getStudent() {
        return new Student(1, "Ngô Quốc Khánh", 21);
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        List<Student> list = new ArrayList<>();
        list.add(new Student(1, "Ngô Quốc Khánh", 21));
        list.add(new Student(2, "Trần Văn A", 22));
        return list;
    }
}
