package com.example.securitypractice.dtos;

import com.example.securitypractice.model.Users;

import java.util.List;

public class WorkflowDTO {
    private Long id;
    private String title;
    private String description;
    private String manager;
    private String color;
    private Long managerId;


    public WorkflowDTO(String title, String description, String color, Long managerId) {
        this.title = title;
        this.description = description;
        this.color = color;
        this.managerId = managerId;
    }

    public Long getManagerId() {
        return managerId;
    }

    public void setManagerId(Long managerId) {
        this.managerId = managerId;
    }

    public WorkflowDTO(Long id, String title, String description, String manager, String color) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.manager = manager;
        this.color = color;
    }

    public WorkflowDTO() {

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

    public String getManager() {
        return manager;
    }

    public void setManager(String manager) {
        this.manager = manager;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
