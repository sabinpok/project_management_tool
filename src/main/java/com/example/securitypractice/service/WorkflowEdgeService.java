package com.example.securitypractice.service;

import com.example.securitypractice.dtos.WorkflowEdgeDTO;
import com.example.securitypractice.model.WorkflowEdges;
import com.example.securitypractice.model.WorkflowNodes;
import com.example.securitypractice.model.Workflows;
import com.example.securitypractice.repo.WorkflowEdgesRepo;
import com.example.securitypractice.repo.WorkflowNodesRepo;
import com.example.securitypractice.repo.WorkflowRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;
import java.util.Optional;

@Service
public class WorkflowEdgeService {

    @Autowired
    private WorkflowEdgesRepo repo;

    @Autowired
    private WorkflowRepo workflowRepo;

    @Autowired
    private WorkflowNodesRepo workflowNodesRepo;

    @Transactional
    public WorkflowEdges createEdge(WorkflowEdgeDTO edge) {
        Timestamp currentTimestampMillis = new Timestamp(System.currentTimeMillis());

        Workflows workflows = workflowRepo.findById(edge.getWorkflowId())
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Workflow not found with id: " + edge.getWorkflowId()
                        ));
        WorkflowEdges w = new WorkflowEdges();
        w.setWorkflowId(workflows);
        WorkflowNodes ns = workflowNodesRepo.findById(edge.getNodeSource())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Workflow not found with id: " + edge.getWorkflowId()
                ));

        WorkflowNodes nd = workflowNodesRepo.findById(edge.getNodeTarget())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Workflow not found with id: " + edge.getWorkflowId()
                ));

        w.setSource(ns);
        w.setTarget(nd);
        w.setCreatedAt(currentTimestampMillis);
        w.setUpdatedAt(currentTimestampMillis);
        return repo.save(w);
    }

    public void deleteEdge(Long id) {
        repo.deleteById(id);
    }
}
