package com.example.studentapp.controller;

import com.example.studentapp.model.Student;
import com.example.studentapp.service.StudentService;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;
import java.util.List;
@CrossOrigin(origins = "http://localhost:3001")
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // POST
    @PostMapping
    public String createStudent(@RequestBody Student student) {
        service.createStudent(student);
        return "Student created";
    }

    // GET ALL
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }


    @PostConstruct
    public void init() {
        System.out.println("✅ StudentController LOADED");
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Object getStudent(@PathVariable int id) {
        Student student = service.getStudentById(id);

        if (student == null) {
            return "Student not found";
        }

        return student;
    }

    // PUT
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student student) {
        int rows = service.updateStudent(id, student);

        if (rows == 0) {
            return "Student not found";
        }

        return "Student updated";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        int rows = service.deleteStudent(id);

        if (rows == 0) {
            return "Student not found";
        }

        return "Student deleted";
    }
}