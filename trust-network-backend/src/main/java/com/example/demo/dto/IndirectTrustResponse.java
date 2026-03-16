package com.example.demo.dto;

public class IndirectTrustResponse {

    private Long userId;
    private Long throughUserId;

    public IndirectTrustResponse(Long userId, Long throughUserId) {
        this.userId = userId;
        this.throughUserId = throughUserId;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getThroughUserId() {
        return throughUserId;
    }
}