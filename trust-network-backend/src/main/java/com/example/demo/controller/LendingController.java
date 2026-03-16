package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.LendingResponse;
import com.example.demo.service.LendingService;

@RestController
@RequestMapping("/lending")
@CrossOrigin
public class LendingController {

    @Autowired
    private LendingService lendingService;


    // ---------------- SIMULATE LENDING ----------------

    @GetMapping("/simulate")
    public LendingResponse simulate(

            @RequestParam double amount,
            @RequestParam double interest,
            @RequestParam int months,
            @RequestParam double trustScore

    ) {

        return lendingService.simulate(

                amount,
                interest,
                months,
                trustScore

        );

    }

}