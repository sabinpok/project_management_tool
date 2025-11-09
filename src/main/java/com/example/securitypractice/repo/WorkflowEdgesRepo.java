package com.example.securitypractice.repo;

import com.example.securitypractice.dtos.WorkflowEdgeDTO;
import com.example.securitypractice.model.WorkflowEdges;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

@Repository
public interface WorkflowEdgesRepo extends JpaRepository<WorkflowEdges, Long> {

    @Query(value = "SELECT id, source_id, target_id, workflow_id, created_at, updated_at FROM workflow_edges WHERE workflow_id = :id", nativeQuery = true)
    List<WorkflowEdgeDTO> getWorkflowEdges(Long id);


    @Modifying
    @Query(value = """
            INSERT INTO workflow_edges (source_id, target_id, workflow_id, created_at, updated_at)
            VALUES (:nodeSource, :nodeTarget, :id, :date, :date)
            """, nativeQuery = true)
    WorkflowEdges createEdge(Long id, Long nodeSource, Long nodeTarget, Timestamp date);
}
