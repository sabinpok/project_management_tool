package com.example.securitypractice.dtos;

import com.example.securitypractice.model.WorkflowEdges;
import com.example.securitypractice.model.WorkflowNodes;

import java.util.List;

public class WorkflowInfoDTO {

    private List<WorkflowNodeDTO> nodes;
    private List<WorkflowEdgeDTO> edges;

    public WorkflowInfoDTO(List<WorkflowNodeDTO> nodes, List<WorkflowEdgeDTO> edges) {
        this.nodes = nodes;
        this.edges = edges;
    }

    public List<WorkflowNodeDTO> getNodes() {
        return nodes;
    }

    public void setNodes(List<WorkflowNodeDTO> nodes) {
        this.nodes = nodes;
    }

    public List<WorkflowEdgeDTO> getEdges() {
        return edges;
    }

    public void setEdges(List<WorkflowEdgeDTO> edges) {
        this.edges = edges;
    }

    @Override
    public String toString() {
        return "WorkflowInfo{" +
                "nodes=" + nodes +
                ", edges=" + edges +
                '}';
    }
}
