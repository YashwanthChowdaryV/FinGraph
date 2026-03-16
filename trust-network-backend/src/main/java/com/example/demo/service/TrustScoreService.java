package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.TrustScore;
import com.example.demo.model.Transaction;
import com.example.demo.model.TrustRelationship;
import com.example.demo.repository.TrustScoreRepository;
import com.example.demo.repository.TransactionRepository;
import com.example.demo.repository.TrustRelationshipRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TrustScoreService {

    @Autowired
    private TrustScoreRepository trustScoreRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private TrustRelationshipRepository trustRelationshipRepository;

    public TrustScore calculateTrustScore(Long userId) {

        List<Transaction> sentTransactions = transactionRepository.findBySenderId(userId);
        List<TrustRelationship> connections = trustRelationshipRepository.findByUserId(userId);

        int totalTransactions = sentTransactions.size();

        double totalAmount = 0;

        for (Transaction t : sentTransactions) {
            totalAmount += t.getAmount();
        }

        int networkSize = connections.size();

        double score =
                (totalTransactions * 1)
                        + (totalAmount / 1000)
                        + (networkSize * 2);

        Optional<TrustScore> existing = trustScoreRepository.findByUserId(userId);

        TrustScore trustScore;

        if (existing.isPresent()) {
            trustScore = existing.get();
            trustScore.setScore(score);
        } else {
            trustScore = new TrustScore();
            trustScore.setUserId(userId);
            trustScore.setScore(score);
        }

        trustScore.setLastUpdated(LocalDateTime.now());

        return trustScoreRepository.save(trustScore);
    }
}