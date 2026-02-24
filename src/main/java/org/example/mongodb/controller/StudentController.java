package org.example.mongodb.controller;

import org.example.mongodb.entity.Student;
import org.example.mongodb.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping()
    public Student CreateStudent(@RequestBody Student student){
       return studentService.createStudent(student);
    }

    @GetMapping("/{id}")
    public Student fetchById(@PathVariable String id){
        return studentService.fetchById(id);
    }

    @GetMapping
    public List<Student> fetchAll(){
        return studentService.findAll();
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable String id, @RequestBody Student student){
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable String id){
        return studentService.deleteStudent(id);
    }
}
