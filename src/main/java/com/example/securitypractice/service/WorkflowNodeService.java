package com.example.securitypractice.service;

import com.example.securitypractice.dtos.WorkflowNodeDTO;
import com.example.securitypractice.model.Users;
import com.example.securitypractice.model.WorkflowNodes;
import com.example.securitypractice.model.Workflows;
import com.example.securitypractice.repo.UserRepo;
import com.example.securitypractice.repo.WorkflowNodesRepo;
import com.example.securitypractice.repo.WorkflowRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;

@Service
public class WorkflowNodeService {

    @Autowired
    private WorkflowNodesRepo repo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private WorkflowRepo workflowRepo;

    @Transactional
    public void updateNodePosition(Long id, Integer xPos, Integer yPos) {
        System.out.println(id);
        System.out.println(xPos);
        System.out.println(yPos);
        repo.updateNodePosition(id, xPos, yPos);
    }

    public void addNode(WorkflowNodeDTO request) {

        Timestamp currentTimestampMillis = new Timestamp(System.currentTimeMillis());

        Users u = userRepo.findById(request.getAssignee())
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Workflow not found with id: " + request.getId()
        ));

        Workflows workflows = workflowRepo.findById(request.getWorkflowId())
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Workflow not found with id: " + request.getId()
        ));

        WorkflowNodes n = new WorkflowNodes();

        n.setLabel(request.getLabel());
        n.setType(request.getType());
        n.setStatus(request.getStatus());
        n.setAssignee(u);
        n.setWorkflowId(workflows);
        n.setxPosition(250);
        n.setyPosition(250);
        n.setCreatedAt(currentTimestampMillis);
        n.setUpdatedAt(currentTimestampMillis);

        repo.save(n);

    }

    public void deleteNode(Long id) {
        repo.deleteById(id);
    }

    public void updateStatus(Long id, Integer updatedStatus) {

        WorkflowNodes node = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Node not found with id: " + id
        ));

        node.setStatus(updatedStatus);
        repo.save(node);

    }
}
