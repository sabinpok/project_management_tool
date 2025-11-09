package com.example.securitypractice.controller;

import com.example.securitypractice.model.Student;
import com.example.securitypractice.model.UserPrincipal;
import com.example.securitypractice.service.MyUserDetailsService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173/")
@RestController
public class StudentController {

    private List<Student> students = new ArrayList<>(List.of(
            new Student(1, "swag", 100)
    ));

    @GetMapping("/api/students")
    public List<Student> getStudents(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        String username = userPrincipal.getUsername();
        System.out.println(username + " IN CONTROLLER");
        return students;
    }


    // CSRF Token is used as authourization, can't do post/delete/put req without it
    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");


    }

    @PostMapping("/students")
    public void addStudent(@RequestBody Student student) {
        students.add(student);
    }
}
