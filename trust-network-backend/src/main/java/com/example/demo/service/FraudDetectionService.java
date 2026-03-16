package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Transaction;
import com.example.demo.repository.TransactionRepository;
import com.example.demo.repository.TrustScoreRepository;
import com.example.demo.model.TrustScore;

import java.util.List;
import java.util.Optional;

@Service
public class FraudDetectionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private TrustScoreRepository trustScoreRepository;

    public int calculateRiskScore(Transaction transaction) {

        int riskScore = 0;

        // Rule 1: Large transaction
        if (transaction.getAmount() > 10000) {
            riskScore += 40;
        }

        // Rule 2: Too many transactions
        List<Transaction> previous =
                transactionRepository.findBySenderId(transaction.getSenderId());

        if (previous.size() > 10) {
            riskScore += 30;
        }

        // Rule 3: Low trust score
        Optional<TrustScore> trustScore =
                trustScoreRepository.findByUserId(transaction.getSenderId());

        if (trustScore.isPresent()) {

            if (trustScore.get().getScore() < 10) {
                riskScore += 20;
            }

        } else {
            riskScore += 10;
        }

        return riskScore;
    }

    public boolean isFraudulent(int riskScore) {

        return riskScore > 50;
    }
}