package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.TrustRelationship;
import com.example.demo.repository.TrustRelationshipRepository;
import com.example.demo.dto.IndirectTrustResponse;
import com.example.demo.dto.GraphNode;
import com.example.demo.dto.GraphEdge;
import com.example.demo.dto.GraphResponse;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

@Service
public class TrustService {

    @Autowired
    private TrustRelationshipRepository trustRelationshipRepository;

    /*
     * Create or update trust relationship
     */

    public TrustRelationship updateTrust(Long userId, Long connectedUserId) {

        Optional<TrustRelationship> relationship =
                trustRelationshipRepository
                .findByUserIdAndConnectedUserId(userId, connectedUserId);

        TrustRelationship trustRelationship;

        if (relationship.isPresent()) {

            trustRelationship = relationship.get();

            trustRelationship.setInteractionCount(
                    trustRelationship.getInteractionCount() + 1
            );

            trustRelationship.setLastInteraction(LocalDateTime.now());

        } else {

            trustRelationship = new TrustRelationship();

            trustRelationship.setUserId(userId);
            trustRelationship.setConnectedUserId(connectedUserId);
            trustRelationship.setInteractionCount(1);
            trustRelationship.setLastInteraction(LocalDateTime.now());
        }

        return trustRelationshipRepository.save(trustRelationship);
    }

    /*
     * Direct trust network
     */

    public List<TrustRelationship> getUserNetwork(Long userId) {

        return trustRelationshipRepository.findByUserId(userId);
    }

    /*
     * Indirect Trust (Transitive Trust)
     *
     * A -> B
     * B -> C
     * Result:
     * A indirectly trusts C through B
     */

    public List<IndirectTrustResponse> getIndirectTrust(Long userId) {

        List<TrustRelationship> directConnections =
                trustRelationshipRepository.findByUserId(userId);

        List<IndirectTrustResponse> result = new ArrayList<>();

        for (TrustRelationship relation : directConnections) {

            Long intermediateUser = relation.getConnectedUserId();

            List<TrustRelationship> secondLevel =
                    trustRelationshipRepository
                    .findByUserId(intermediateUser);

            for (TrustRelationship second : secondLevel) {

                result.add(
                        new IndirectTrustResponse(
                                second.getConnectedUserId(),
                                intermediateUser
                        )
                );
            }
        }

        return result;
    }

    /*
     * Trust Graph Visualization
     *
     * Returns full network graph
     */

    public GraphResponse getTrustGraph(Long userId) {

        List<TrustRelationship> relationships =
                trustRelationshipRepository.findAll();

        List<GraphNode> nodes = new ArrayList<>();
        List<GraphEdge> edges = new ArrayList<>();

        Set<Long> addedNodes = new HashSet<>();

        for (TrustRelationship relation : relationships) {

            Long user = relation.getUserId();
            Long connectedUser = relation.getConnectedUserId();

            if (!addedNodes.contains(user)) {

                nodes.add(
                        new GraphNode(
                                user,
                                "User " + user
                        )
                );

                addedNodes.add(user);
            }

            if (!addedNodes.contains(connectedUser)) {

                nodes.add(
                        new GraphNode(
                                connectedUser,
                                "User " + connectedUser
                        )
                );

                addedNodes.add(connectedUser);
            }

            edges.add(
                    new GraphEdge(
                            user,
                            connectedUser,
                            relation.getInteractionCount()
                    )
            );
        }

        return new GraphResponse(nodes, edges);
    }
}