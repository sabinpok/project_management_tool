package com.example.securitypractice.controller;

import com.example.securitypractice.dtos.WorkflowEdgeDTO;
import com.example.securitypractice.model.WorkflowEdges;
import com.example.securitypractice.service.WorkflowEdgeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class WorkflowEdgeController {

    @Autowired
    private WorkflowEdgeService service;

    @PostMapping("/workflow-edges")
    public WorkflowEdges createEdge(@RequestBody WorkflowEdgeDTO request){
        System.out.println(request.getWorkflowId());
        System.out.println(request.getNodeSource());
        System.out.println(request.getNodeTarget());
        return service.createEdge(request);
    }

    @DeleteMapping("/workflow-edges/{id}")
    public void deleteEdge(@PathVariable("id") Long id){
        service.deleteEdge(id);
    }

}
