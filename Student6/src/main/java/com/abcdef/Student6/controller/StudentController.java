package com.abcdef.Student6.controller;

import com.abcdef.Student6.model.Student;
import com.abcdef.Student6.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student6")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Student createStudentDtails(@RequestBody Student student) {
        return studentService.createStudentDtails(student);
    }

    @GetMapping("/{studentId}")
    public Student getStudent(@PathVariable String studentId) {
        return studentService.getStudent(studentId);
    }

    @GetMapping
    public List<Student> getAllStudent() {
        return studentService.getAllStudent();
    }

    @PutMapping
    public Student updateStudent(@RequestBody Student student) {
        return studentService.updateStudent(student);
    }

    @DeleteMapping("/{studentId}")
    public String deleteStudent(@PathVariable String studentId){

        studentService.deleteStudent(studentId);

        return "Student Deleted Successfully";
    }
}