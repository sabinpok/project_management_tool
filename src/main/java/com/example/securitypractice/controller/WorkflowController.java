package com.example.securitypractice.controller;

import com.example.securitypractice.dtos.UserDTO;
import com.example.securitypractice.dtos.WorkflowDTO;
import com.example.securitypractice.dtos.WorkflowDeveloperDTO;
import com.example.securitypractice.dtos.WorkflowInfoDTO;
import com.example.securitypractice.model.UserPrincipal;
import com.example.securitypractice.service.WorkflowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class WorkflowController {

    @Autowired
    private WorkflowService service;

    @GetMapping("/workflows")
    public List<WorkflowDTO> getWorkflows(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        return service.getWorkflows(userPrincipal);
    }

    @GetMapping("/workflows/{id}/info")
    public WorkflowInfoDTO getWorkflowInfo(@PathVariable("id")Long id) {
        System.out.println(id);
        return service.getWorkflowInfo(id);
    }

    @GetMapping("/workflows/{id}/developers")
    public List<UserDTO> getDevelopersOfWorkflow(@PathVariable("id")Long id) {
        return service.getDevelopersOfWorkflow(id);
    }

    @PostMapping("/workflows-post")
    public void addWorkflow(@RequestBody WorkflowDTO workflow) {
        service.addWorkflow(workflow);
    }

    @PostMapping("/workflows-post/developer")
    public void addDeveloperToWorkflow(@RequestBody WorkflowDeveloperDTO req){
        System.out.println(req.getDevId());
        System.out.println(req.getWorkflowId());
        service.addDeveloperToWorkflow(req.getDevId(), req.getWorkflowId());
    }

    @DeleteMapping("/workflows-delete/{id}")
    public void deleteWorkflow(@PathVariable("id") Long id) {
        service.deleteWorkflow(id);
    }

    @DeleteMapping("/workflows-delete/{workflowId}/developers/{devId}")
    public void deleteDevFromWorkflow(@PathVariable("workflowId") Long workflowId, @PathVariable("devId") Long devId) {
        service.deleteDevFromWorkflow(workflowId, devId);
    }

}
