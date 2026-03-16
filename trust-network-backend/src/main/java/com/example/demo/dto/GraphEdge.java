package com.example.demo.dto;

public class GraphEdge {

    private Long source;
    private Long target;
    private int weight;

    public GraphEdge(Long source, Long target, int weight) {
        this.source = source;
        this.target = target;
        this.weight = weight;
    }

    public Long getSource() {
        return source;
    }

    public Long getTarget() {
        return target;
    }

    public int getWeight() {
        return weight;
    }
}