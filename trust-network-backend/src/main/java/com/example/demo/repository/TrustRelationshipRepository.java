package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.TrustRelationship;

import java.util.List;
import java.util.Optional;

@Repository
public interface TrustRelationshipRepository extends JpaRepository<TrustRelationship, Long> {

    Optional<TrustRelationship> findByUserIdAndConnectedUserId(Long userId, Long connectedUserId);

    List<TrustRelationship> findByUserId(Long userId);
}