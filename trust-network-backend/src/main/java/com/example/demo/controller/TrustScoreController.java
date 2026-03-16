package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.TrustScore;
import com.example.demo.service.TrustScoreService;

@RestController
@RequestMapping("/trust-score")
public class TrustScoreController {

    @Autowired
    private TrustScoreService trustScoreService;

    @GetMapping("/calculate/{userId}")
    public TrustScore calculateScore(@PathVariable Long userId) {

        return trustScoreService.calculateTrustScore(userId);
    }
}