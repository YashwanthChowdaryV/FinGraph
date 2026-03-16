package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.model.WalletLedger;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.WalletLedgerRepository;

@Service
public class WalletService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WalletLedgerRepository ledgerRepository;

    public void transfer(Long senderId, Long receiverId, Double amount, Long transactionId){

        User sender = userRepository.findById(senderId)
                .orElseThrow();

        User receiver = userRepository.findById(receiverId)
                .orElseThrow();

        if(sender.getWalletBalance() < amount){
            throw new RuntimeException("Insufficient balance");
        }

        sender.setWalletBalance(
                sender.getWalletBalance() - amount
        );

        receiver.setWalletBalance(
                receiver.getWalletBalance() + amount
        );

        userRepository.save(sender);
        userRepository.save(receiver);

        WalletLedger debit = new WalletLedger();

        debit.setUserId(senderId);
        debit.setTransactionId(transactionId);
        debit.setType("DEBIT");
        debit.setAmount(amount);
        debit.setBalanceAfter(sender.getWalletBalance());

        ledgerRepository.save(debit);

        WalletLedger credit = new WalletLedger();

        credit.setUserId(receiverId);
        credit.setTransactionId(transactionId);
        credit.setType("CREDIT");
        credit.setAmount(amount);
        credit.setBalanceAfter(receiver.getWalletBalance());

        ledgerRepository.save(credit);
    }

}