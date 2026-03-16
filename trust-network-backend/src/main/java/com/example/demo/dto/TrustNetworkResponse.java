package com.example.demo.dto;

import com.example.demo.model.TrustRelationship;
import java.util.List;

public class TrustNetworkResponse {

    private Long userId;
    private List<TrustRelationship> connections;

    public TrustNetworkResponse(Long userId,
                                List<TrustRelationship> connections) {
        this.userId = userId;
        this.connections = connections;
    }

    public Long getUserId() {
        return userId;
    }

    public List<TrustRelationship> getConnections() {
        return connections;
    }
}