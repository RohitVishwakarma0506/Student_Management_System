package com.abcdef.Student6.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_dtails")
public class Student {


    private String studentName;
    private String studentEmail;
    private String studentNo;
    @Id
    private String studentId;


    public Student()
    {

    }
    public Student(String studentName, String studentEmail, String studentNo, String studentId) {
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.studentNo = studentNo;
        this.studentId = studentId;
    }

    public String getStudentNo() {
        return studentNo;
    }

    public void setStudentNo(String studentNo) {
        this.studentNo = studentNo;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

}
