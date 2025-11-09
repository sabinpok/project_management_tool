package com.example.securitypractice.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
public class WorkflowEdges {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "workflow_id")
    private Workflows workflowId;

    @ManyToOne
    private WorkflowNodes source;

    @ManyToOne
    private WorkflowNodes target;

    @CreationTimestamp
    private Timestamp createdAt;

    public WorkflowEdges(Workflows workflowId, WorkflowNodes source, WorkflowNodes target, Timestamp createdAt, Timestamp updatedAt) {
        this.workflowId = workflowId;
        this.source = source;
        this.target = target;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public WorkflowEdges(Workflows workflowId, WorkflowNodes source, WorkflowNodes target) {
        this.workflowId = workflowId;
        this.source = source;
        this.target = target;
    }

    public WorkflowEdges() {
    }

    @UpdateTimestamp
    private Timestamp updatedAt;

    @Override
    public String toString() {
        return "WorkflowEdges{" +
                "id=" + id +
                ", workflowId=" + workflowId +
                ", source=" + source +
                ", target=" + target +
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

    public Workflows getWorkflowId() {
        return workflowId;
    }

    public void setWorkflowId(Workflows workflowId) {
        this.workflowId = workflowId;
    }

    public WorkflowNodes getSource() {
        return source;
    }

    public void setSource(WorkflowNodes source) {
        this.source = source;
    }

    public WorkflowNodes getTarget() {
        return target;
    }

    public void setTarget(WorkflowNodes target) {
        this.target = target;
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
