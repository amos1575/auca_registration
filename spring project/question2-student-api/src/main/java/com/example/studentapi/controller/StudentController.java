package com.example.studentapi.controller;

import com.example.studentapi.model.Student;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private List<Student> students = new ArrayList<>();

    public StudentController() {
        // Sample students
        students.add(new Student(1L, "John", "Doe", "john@example.com", "Computer Science", 3.8));
        students.add(new Student(2L, "Jane", "Smith", "jane@example.com", "Computer Science", 3.9));
        students.add(new Student(3L, "Alice", "Johnson", "alice@example.com", "Mathematics", 3.7));
        students.add(new Student(4L, "Bob", "Williams", "bob@example.com", "Physics", 3.5));
        students.add(new Student(5L, "Carol", "Brown", "carol@example.com", "Computer Science", 3.6));
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    @GetMapping("/{studentId}")
    public Student getStudentById(@PathVariable Long studentId) {
        return students.stream().filter(s -> s.getStudentId().equals(studentId)).findFirst().orElse(null);
    }

    @GetMapping("/major/{major}")
    public List<Student> getStudentsByMajor(@PathVariable String major) {
        return students.stream().filter(s -> s.getMajor().equalsIgnoreCase(major)).toList();
    }

    @GetMapping("/filter")
    public List<Student> filterByGPA(@RequestParam Double gpa) {
        return students.stream().filter(s -> s.getGpa() >= gpa).toList();
    }

    @PostMapping
    public void addStudent(@RequestBody Student student) {
        students.add(student);
    }

    @PutMapping("/{studentId}")
    public void updateStudent(@PathVariable Long studentId, @RequestBody Student updatedStudent) {
        students.replaceAll(s -> s.getStudentId().equals(studentId) ? updatedStudent : s);
    }
}