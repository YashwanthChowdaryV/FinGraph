package com.example.demo.dto;

public class GraphNode {

    private Long id;
    private String label;

    public GraphNode(Long id, String label) {
        this.id = id;
        this.label = label;
    }

    public Long getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }
}