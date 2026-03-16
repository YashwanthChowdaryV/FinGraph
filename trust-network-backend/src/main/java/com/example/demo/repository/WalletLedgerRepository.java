package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.WalletLedger;

import java.util.List;

public interface WalletLedgerRepository
        extends JpaRepository<WalletLedger, Long>{

    List<WalletLedger> findByUserId(Long userId);

}