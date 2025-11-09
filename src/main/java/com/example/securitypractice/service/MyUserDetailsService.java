package com.example.securitypractice.service;

import com.example.securitypractice.model.UserPrincipal;
import com.example.securitypractice.model.Users;
import com.example.securitypractice.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

    /*
    User Details Service
        - core interface w purpose to load user-specific data
        - bridge between application user storage and Spring Security authentication mechanism
     */



@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo repo;


    // UserDetailsService is an interface, must implement the class functions
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = repo.findByUsername(username); // call repo method

        if(user==null) {
            System.out.println("not found");
            throw new UsernameNotFoundException("not found");
        }
//        System.out.println(user.toString());

        return new UserPrincipal(user);
    }
}
