package com.example.securitypractice.model;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/*
User Principal refers to the user that is currently trying to access the application/login
 */


public class UserPrincipal implements UserDetails {

    private Users user;

    public UserPrincipal(Users user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
//        System.out.println("THIS RUNS");
        if (user.getRole() == 0) {
            System.out.println("GIVING ROLE ADMIN");
            return Collections.singleton( new SimpleGrantedAuthority("ROLE_ADMIN"));
        } else if (user.getRole() == 1) {
            System.out.println("GIVING ROLE MANAGER");
            return Collections.singleton( new SimpleGrantedAuthority("ROLE_MANAGER"));
        } else {
            System.out.println("GIVING ROLE USER");
            return Collections.singleton( new SimpleGrantedAuthority("ROLE_USER"));
        }
    }

    @Override
    public String getPassword() {
//        System.out.println("THIS RUNS 2");

        return user.getPassword();
    }

    @Override
    public String getUsername() {
//        System.out.println("THIS RUNS 3");

        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
