package com.example.securitypractice.dtos;

public class WorkflowDeveloperDTO {

    private Long devId;
    private Long workflowId;

    public WorkflowDeveloperDTO() {
    }

    public WorkflowDeveloperDTO(Long devId, Long workflowId) {
        this.devId = devId;
        this.workflowId = workflowId;
    }

    public Long getDevId() {
        return devId;
    }

    public void setDevId(Long devId) {
        this.devId = devId;
    }

    public Long getWorkflowId() {
        return workflowId;
    }

    public void setWorkflowId(Long workflowId) {
        this.workflowId = workflowId;
    }
}
