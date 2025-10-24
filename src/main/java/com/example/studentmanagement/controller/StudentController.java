package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // 1️⃣ Endpoint GET: Menampilkan daftar student
    @GetMapping
    public List<Student> getStudents() {
        return studentService.getAllStudents();
    }

    // 2️⃣ Endpoint POST: Menambah student baru (optional)
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }
}
