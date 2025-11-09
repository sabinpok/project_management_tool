package com.example.securitypractice.dtos;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class WorkflowEdgeDTO {
    private Long id;
    private Long nodeSource;
    private Long nodeTarget;
    private Long workflowId;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    @Override
    public String toString() {
        return "WorkflowEdgeDTO{" +
                "id=" + id +
                ", nodeSource=" + nodeSource +
                ", nodeTarget=" + nodeTarget +
                ", workflowId=" + workflowId +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getNodeSource() {
        return nodeSource;
    }

    public void setNodeSource(Long nodeSource) {
        this.nodeSource = nodeSource;
    }

    public Long getNodeTarget() {
        return nodeTarget;
    }

    public void setNodeTarget(Long nodeTarget) {
        this.nodeTarget = nodeTarget;
    }

    public Long getWorkflowId() {
        return workflowId;
    }

    public void setWorkflowId(Long workflowId) {
        this.workflowId = workflowId;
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

    public WorkflowEdgeDTO() {
    }

    public WorkflowEdgeDTO(Long id, Long nodeSource, Long nodeTarget, Long workflowId, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.nodeSource = nodeSource;
        this.nodeTarget = nodeTarget;
        this.workflowId = workflowId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public WorkflowEdgeDTO(Long workflowId, Long nodeSource, Long nodeTarget) {
        this.nodeSource = nodeSource;
        this.nodeTarget = nodeTarget;
        this.workflowId = workflowId;
    }
}
