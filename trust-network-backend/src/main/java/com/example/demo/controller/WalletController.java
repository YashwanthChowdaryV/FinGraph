package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@RestController
@RequestMapping("/wallet")
@CrossOrigin(origins = "*")
public class WalletController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/{userId}")
    public Double getWalletBalance(@PathVariable Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(user.getWalletBalance() == null) {
            return 0.0;
        }

        return user.getWalletBalance();
    }

    @PostMapping("/add")
    public User addMoney(@RequestParam Long userId,
                         @RequestParam Double amount) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Double balance = user.getWalletBalance();

        if(balance == null) {
            balance = 0.0;
        }

        user.setWalletBalance(balance + amount);

        return userRepository.save(user);
    }
}