package com.mars.spsec.controller;

import com.mars.spsec.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<Student> students = new ArrayList<>(List.of(new Student(1,"wed", 20),new Student(2,"XXS", 30),new Student(3,"SDSD", 40)));
    @GetMapping("/students")
    public List<Student> getStudents(HttpServletRequest request) {
        return students;

    }
    @GetMapping("/get-CSRF-TOKEN")
    public CsrfToken getToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");

    }
    @PostMapping("/students")
    public Student getStudent(@RequestBody Student student) {
        //commentes spring security studen will all uncommented will not work because the need of csrf Token
        students.add(student);
    return  student;
    }
}
