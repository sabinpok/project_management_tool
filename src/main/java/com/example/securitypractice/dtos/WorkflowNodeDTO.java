package com.example.securitypractice.dtos;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class WorkflowNodeDTO {
    private Long id;
    private String label;
    private String type;
    private Integer status;
    private Long assignee;
    private Long workflowId;
    private Integer xPos;
    private Integer yPos;
    private Timestamp createdAt;
    private Timestamp updatedAt;


    public WorkflowNodeDTO() {
    }

    public WorkflowNodeDTO(String label, String type, Integer status, Long assignee, Long workflowId, Integer xPos, Integer yPos) {
        this.label = label;
        this.type = type;
        this.status = status;
        this.assignee = assignee;
        this.workflowId = workflowId;
        this.xPos = xPos;
        this.yPos = yPos;
    }

    public WorkflowNodeDTO(Long id, String label, String type, Integer status, Long assignee, Long workflowId, Integer xPos, Integer yPos, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.label = label;
        this.type = type;
        this.status = status;
        this.assignee = assignee;
        this.workflowId = workflowId;
        this.xPos = xPos;
        this.yPos = yPos;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Long getAssignee() {
        return assignee;
    }

    public void setAssignee(Long assignee) {
        this.assignee = assignee;
    }

    public Long getWorkflowId() {
        return workflowId;
    }

    public void setWorkflowId(Long workflowId) {
        this.workflowId = workflowId;
    }

    public Integer getxPos() {
        return xPos;
    }

    public void setxPos(Integer xPos) {
        this.xPos = xPos;
    }

    public Integer getyPos() {
        return yPos;
    }

    public void setyPos(Integer yPos) {
        this.yPos = yPos;
    }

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

