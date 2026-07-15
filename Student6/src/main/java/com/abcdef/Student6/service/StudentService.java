package com.abcdef.Student6.service;

import com.abcdef.Student6.model.Student;

import java.util.List;

public interface StudentService {

    Student createStudentDtails(Student student);
    Student getStudent(String studentId);

    List<Student> getAllStudent();

    Student updateStudent(Student student);

    void deleteStudent(String studentId);
}
