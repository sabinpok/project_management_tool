package com.example.securitypractice.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Workflows {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    @ManyToOne
    @JoinColumn(name = "workflow_manager")
    private Users manager;

    private String colour;

    @ManyToMany
    @JoinTable(
            name = "workflow_developers",
            joinColumns = @JoinColumn(name = "workflows_id"),
            inverseJoinColumns = @JoinColumn(name = "users_id")
    )
    private Set<Users> developers = new HashSet<>();

    @CreationTimestamp
    private Timestamp createdAt;

    @UpdateTimestamp
    private Timestamp updatedAt;

    public Workflows(String title, String description, Users manager, String colour) {
        this.title = title;
        this.description = description;
        this.manager = manager;
        this.colour = colour;
    }

    public Workflows() {
    }

    public Workflows(Long id, String title, String description, Users manager, String colour, Set<Users> developers, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.manager = manager;
        this.colour = colour;
        this.developers = developers;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Users getManager() {
        return manager;
    }

    public void setManager(Users manager) {
        this.manager = manager;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public Set<Users> getDevelopers() {
        return developers;
    }

    public void setDevelopers(Set<Users> developers) {
        this.developers = developers;
    }

    public void addDeveloper(Users user) { this.developers.add(user); }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }



}
