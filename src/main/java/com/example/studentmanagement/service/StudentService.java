package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public StudentService() {
        students.add(new Student("001", "Ahmad Budi", LocalDate.of(2002, 5, 10), "Jakarta"));
        students.add(new Student("002", "Chandra Wijaya", LocalDate.of(2001, 8, 22), "Bandung"));
        students.add(new Student("003", "Dewi Lestari", LocalDate.of(2003, 2, 15), "Surabaya"));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student addStudent(Student student) {
        students.add(student);
        return student;
    }
}
