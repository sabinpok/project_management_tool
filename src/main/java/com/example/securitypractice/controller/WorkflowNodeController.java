package com.example.securitypractice.controller;

import com.example.securitypractice.dtos.WorkflowNodeDTO;
import com.example.securitypractice.service.WorkflowNodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
public class WorkflowNodeController {

    @Autowired
    private WorkflowNodeService service;

    @PatchMapping("/workflow-nodes/{id}/position")
    public void updateNodePosition(@PathVariable("id") Long id,@RequestBody Map<String, Integer> request) {
//        System.out.println(id);
//        System.out.println(request.get("xPosition"));
//        System.out.println(request.get("yPosition"));
        service.updateNodePosition(id, request.get("xPosition"), request.get("yPosition"));
    }

    @PostMapping("/workflow-nodes")
    public void addNode(@RequestBody WorkflowNodeDTO request) {
        service.addNode(request);
    }

    @DeleteMapping("/workflow-nodes/{id}")
    public void deleteNode(@PathVariable("id") Long id) {
        System.out.println(id);
        service.deleteNode(id);
    }

    @PatchMapping("/workflow-nodes/{id}/change-status/{updatedStatus}")
    public void updateStatus(@PathVariable("id") Long id, @PathVariable("updatedStatus") Integer updatedStatus) {
        if (updatedStatus > 2 || updatedStatus < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "status value invalid");
        }
        service.updateStatus(id, updatedStatus);
    }
}
