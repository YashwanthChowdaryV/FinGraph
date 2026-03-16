package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.TrustRelationship;
import com.example.demo.service.TrustService;
import com.example.demo.dto.TrustNetworkResponse;
import com.example.demo.dto.GraphResponse;
import com.example.demo.dto.IndirectTrustResponse;

import java.util.List;

@RestController
@RequestMapping("/trust")
public class TrustController {

    @Autowired
    private TrustService trustService;

    @PostMapping("/update")
    public TrustRelationship updateTrust(
            @RequestParam Long userId,
            @RequestParam Long connectedUserId) {

        return trustService.updateTrust(userId, connectedUserId);
    }

    @GetMapping("/network/{userId}")
    public TrustNetworkResponse getNetwork(@PathVariable Long userId) {

        List<TrustRelationship> network = trustService.getUserNetwork(userId);

        return new TrustNetworkResponse(userId, network);
    }

    /*
     * NEW API
     * Indirect Trust Graph
     */
    @GetMapping("/graph/{userId}")
    public GraphResponse getGraph(@PathVariable Long userId) {

        return trustService.getTrustGraph(userId);
    }

    @GetMapping("/indirect/{userId}")
    public List<IndirectTrustResponse> getIndirectTrust(@PathVariable Long userId) {

        return trustService.getIndirectTrust(userId);
    }
}
