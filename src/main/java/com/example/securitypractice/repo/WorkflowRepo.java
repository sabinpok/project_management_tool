package com.example.securitypractice.repo;

import com.example.securitypractice.dtos.UserDTO;
import com.example.securitypractice.dtos.WorkflowDTO;
import com.example.securitypractice.dtos.WorkflowDeveloperDTO;
import com.example.securitypractice.model.Workflows;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkflowRepo extends JpaRepository<Workflows, Long> {

    @Query(value = """
            SELECT w.id, w.title, w.description, u.username, w.colour
                 FROM workflows w JOIN users u ON w.workflow_manager = u.id
                 LEFT JOIN workflow_developers wd ON w.id = wd.workflows_id
                 GROUP BY w.id, u.id
        """, nativeQuery = true)
    List<WorkflowDTO> getWorkflows();


    @Query(value = """
            SELECT u.id, u.username, u.role
            FROM workflow_developers w JOIN users u ON w.users_id = u.id
            WHERE w.workflows_id = :id
            """, nativeQuery = true)
    List<UserDTO> getDevelopersOfWorkflow(Long id);

    @Query(value = """
            SELECT w.id, w.title, w.description, u.username, w.colour
                 FROM workflows w JOIN users u ON w.workflow_manager = u.id
                 LEFT JOIN workflow_developers wd ON w.id = wd.workflows_id
                 WHERE w.workflow_manager = :userId
                 GROUP BY w.id, u.id
        """, nativeQuery = true)
    List<WorkflowDTO> getWorkflowsPM(Long userId);

    @Query(value = """
            SELECT w.id, w.title, w.description, u.username, w.colour
                FROM workflows w JOIN users u ON w.workflow_manager = u.id
                LEFT JOIN workflow_developers wd ON w.id = wd.workflows_id
                WHERE wd.users_id = :userId
                GROUP BY w.id, u.id
        """, nativeQuery = true)
    List<WorkflowDTO> getWorkflowsDev(Long userId);

//    @Query(value = """
//            INSERT INTO workflow_developers (users_id, workflows_id)
//            VALUES (:devId, :workflowId)
//            """, nativeQuery = true)
//    void addDeveloperToWorkflow(Long devId, Long workflowId);
}
