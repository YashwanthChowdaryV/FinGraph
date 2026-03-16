package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.Transaction;
import com.example.demo.model.User;
import com.example.demo.model.WalletLedger;

import com.example.demo.repository.TransactionRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.WalletLedgerRepository;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WalletLedgerRepository walletLedgerRepository;

    @Autowired
    private TrustService trustService;

    @Autowired
    private TrustScoreService trustScoreService;

    @Autowired
    private FraudDetectionService fraudDetectionService;


    @Transactional
    public Transaction createTransaction(Transaction transaction) {

        User sender = userRepository.findById(transaction.getSenderId())
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        User receiver = userRepository.findById(transaction.getReceiverId())
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        Double senderBalance = sender.getWalletBalance();
        Double receiverBalance = receiver.getWalletBalance();

        if(senderBalance == null) senderBalance = 0.0;
        if(receiverBalance == null) receiverBalance = 0.0;

        if(senderBalance < transaction.getAmount()){
            throw new RuntimeException("Insufficient wallet balance");
        }

        /* ==========================
           FRAUD RISK CALCULATION
           ========================== */

        int riskScore = fraudDetectionService.calculateRiskScore(transaction);

        transaction.setRiskScore(riskScore);

        transaction.setFlagged(
                fraudDetectionService.isFraudulent(riskScore)
        );

        /* ==========================
           WALLET BALANCE UPDATE
           ========================== */

        senderBalance = senderBalance - transaction.getAmount();
        receiverBalance = receiverBalance + transaction.getAmount();

        sender.setWalletBalance(senderBalance);
        receiver.setWalletBalance(receiverBalance);

        userRepository.save(sender);
        userRepository.save(receiver);

        /* ==========================
           SAVE TRANSACTION
           ========================== */

        Transaction savedTransaction =
                transactionRepository.save(transaction);

        /* ==========================
           DOUBLE ENTRY LEDGER
           ========================== */

        WalletLedger debitLedger = new WalletLedger();

        debitLedger.setUserId(sender.getId());
        debitLedger.setTransactionId(savedTransaction.getId());
        debitLedger.setType("DEBIT");
        debitLedger.setAmount(transaction.getAmount());
        debitLedger.setBalanceAfter(senderBalance);

        walletLedgerRepository.save(debitLedger);

        WalletLedger creditLedger = new WalletLedger();

        creditLedger.setUserId(receiver.getId());
        creditLedger.setTransactionId(savedTransaction.getId());
        creditLedger.setType("CREDIT");
        creditLedger.setAmount(transaction.getAmount());
        creditLedger.setBalanceAfter(receiverBalance);

        walletLedgerRepository.save(creditLedger);

        /* ==========================
           TRUST NETWORK UPDATE
           ========================== */

        trustService.updateTrust(
                transaction.getSenderId(),
                transaction.getReceiverId()
        );

        /* ==========================
           TRUST SCORE UPDATE
           ========================== */

        trustScoreService.calculateTrustScore(transaction.getSenderId());
        trustScoreService.calculateTrustScore(transaction.getReceiverId());

        return savedTransaction;
    }

    /* ==========================
       QUERY METHODS
       ========================== */

    public List<Transaction> getTransactionsBySender(Long senderId){
        return transactionRepository.findBySenderId(senderId);
    }

    public List<Transaction> getTransactionsByReceiver(Long receiverId){
        return transactionRepository.findByReceiverId(receiverId);
    }

    public List<Transaction> getAllTransactions(){
        return transactionRepository.findAll();
    }
}