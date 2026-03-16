package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="wallet_ledger")
public class WalletLedger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Long transactionId;

    private String type;

    private Double amount;

    private Double balanceAfter;

    private LocalDateTime timestamp;

    public WalletLedger(){}

    @PrePersist
    public void prePersist(){
        this.timestamp = LocalDateTime.now();
    }

    public Long getId(){
        return id;
    }

    public Long getUserId(){
        return userId;
    }

    public void setUserId(Long userId){
        this.userId = userId;
    }

    public Long getTransactionId(){
        return transactionId;
    }

    public void setTransactionId(Long transactionId){
        this.transactionId = transactionId;
    }

    public String getType(){
        return type;
    }

    public void setType(String type){
        this.type = type;
    }

    public Double getAmount(){
        return amount;
    }

    public void setAmount(Double amount){
        this.amount = amount;
    }

    public Double getBalanceAfter(){
        return balanceAfter;
    }

    public void setBalanceAfter(Double balanceAfter){
        this.balanceAfter = balanceAfter;
    }

    public LocalDateTime getTimestamp(){
        return timestamp;
    }
}