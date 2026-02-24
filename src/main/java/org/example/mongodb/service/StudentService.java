package org.example.mongodb.service;

import org.example.mongodb.entity.Student;
import org.example.mongodb.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student createStudent(Student student) {
      return studentRepository.save(student);
    }

    public Student fetchById(String id) {
        return studentRepository.findById(id).orElseThrow(() -> {
            throw  new RuntimeException("No user found");
        });
    }

    public List<Student> findAll(){
        return studentRepository.findAll();
    }

    public Student updateStudent(String id, Student student){
        Student fetchedStudent = fetchById(id);
        fetchedStudent.setName(student.getName());
        fetchedStudent.setDepartment(student.getDepartment());
        fetchedStudent.setEmail(student.getEmail());
        fetchedStudent.setSubjects(student.getSubjects());
      return   studentRepository.save(fetchedStudent);

    }


    public String deleteStudent(String id) {
        studentRepository.deleteById(id);
        return "Student Has Been Deleted Successfully!";
    }
}
