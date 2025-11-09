package com.example.securitypractice.service;

import com.example.securitypractice.dtos.*;
import com.example.securitypractice.model.UserPrincipal;
import com.example.securitypractice.model.Users;
import com.example.securitypractice.model.Workflows;
import com.example.securitypractice.repo.UserRepo;
import com.example.securitypractice.repo.WorkflowEdgesRepo;
import com.example.securitypractice.repo.WorkflowNodesRepo;
import com.example.securitypractice.repo.WorkflowRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;
import java.util.List;
import java.util.Set;

@Service
public class WorkflowService {

    @Autowired
    private WorkflowRepo workflowRepository;

    @Autowired
    private UserRepo userRepository;

    @Autowired
    private WorkflowNodesRepo workflowNodesRepo;

    @Autowired
    private WorkflowEdgesRepo workflowEdgesRepo;


    public List<WorkflowDTO> getWorkflows(UserPrincipal userPrincipal) {

        Users u = userRepository.findByUsername(userPrincipal.getUsername());

        Integer userRole = u.getRole();
        Long userId = u.getId();

        if (userRole == 0) {
            return workflowRepository.getWorkflows();
        } else if (userRole == 1) {
            return workflowRepository.getWorkflowsPM(userId);
        }

        return workflowRepository.getWorkflowsDev(userId);
    }

    public WorkflowInfoDTO getWorkflowInfo(Long id) {
        List<WorkflowNodeDTO> nodes = workflowNodesRepo.getWorkflowNodes(id);
        List<WorkflowEdgeDTO> edges = workflowEdgesRepo.getWorkflowEdges(id);
        WorkflowInfoDTO res = new WorkflowInfoDTO(nodes, edges);

        System.out.println(res.toString());
        return res;
    }

    public List<UserDTO> getDevelopersOfWorkflow(Long id) {
        return workflowRepository.getDevelopersOfWorkflow(id);
    }

    public void addWorkflow(WorkflowDTO workflow) {

        Users manager = userRepository.findById(workflow.getManagerId())
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "User not found with id: " + workflow.getManagerId()
        ));

        Workflows w = new Workflows(workflow.getTitle(), workflow.getDescription(), manager, workflow.getColor());

        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        w.setCreatedAt(timestamp);
        w.setUpdatedAt(timestamp);

        workflowRepository.save(w);


    }

    public void addDeveloperToWorkflow(Long devId, Long workflowId) {
        Workflows workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Workflow not found with id: " + workflowId
        ));

        Users dev = userRepository.findById(devId)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Dev not found with id: " + devId
        ));

        workflow.addDeveloper(dev);
        workflowRepository.save(workflow);


    }

    public void deleteWorkflow(Long id) {
        workflowRepository.deleteById(id);
    }

    @Transactional
    public void deleteDevFromWorkflow(Long workflowId, Long devId) {
        Workflows w = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Workflow not found with id: " + workflowId
        ));

        Set<Users> temp = w.getDevelopers();
        Users user = userRepository.findById(devId).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "User not found with id: " + devId
        ));
        temp.remove(user);

        w.setDevelopers(temp);
        workflowRepository.save(w);
        workflowNodesRepo.deleteNodesOfDev(workflowId, devId);

    }
}

