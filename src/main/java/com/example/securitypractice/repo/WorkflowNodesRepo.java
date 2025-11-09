package com.example.securitypractice.repo;

import com.example.securitypractice.dtos.WorkflowNodeDTO;
import com.example.securitypractice.model.WorkflowNodes;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkflowNodesRepo extends JpaRepository<WorkflowNodes, Long> {

    @Query(value = "SELECT id, label, type, status, assignee, workflow_id, x_position, y_position, created_at, updated_at FROM workflow_nodes WHERE workflow_id = :id", nativeQuery = true)
    List<WorkflowNodeDTO> getWorkflowNodes(Long id);


    @Modifying
    @Query(value = """
            UPDATE workflow_nodes
            SET x_position = :xPos, y_position = :yPos
            WHERE id = :id
            """, nativeQuery = true)
    void updateNodePosition(Long id, Integer xPos, Integer yPos);

    @Modifying
    @Query(value = """
            DELETE FROM workflow_nodes
            WHERE workflow_id = :workflowId AND assignee = :devId
            """, nativeQuery = true)
    void deleteNodesOfDev(Long workflowId, Long devId);
}
