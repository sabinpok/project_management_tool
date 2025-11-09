package com.example.securitypractice.controller;

import com.example.securitypractice.model.Users;
import com.example.securitypractice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173/")
@RestController
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public Users register(@RequestBody Users user) {
        return service.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody Users user) {
        System.out.println(user);
        return service.verify(user);
    }

    @DeleteMapping("/user-delete/{id}")
    public void deleteUser(@PathVariable("id") Long id) {
        service.deleteUser(id);
    }

    @GetMapping("/api/delete-project")
    public String test() {
        Authentication authtest = SecurityContextHolder.getContext().getAuthentication();
        boolean hasRole = authtest.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ADMIN"));

        if(hasRole){
            System.out.println("HAS CORRECT ROLE");
        } else{
            System.out.println("WRONG ROLE");
        }

//        System.out.println("this runs");
        return service.test();
    }
}
