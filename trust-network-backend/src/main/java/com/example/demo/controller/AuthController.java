package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.auth.LoginRequest;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {

        Optional<User> user =
                userRepository.findByEmail(request.getEmail());

        if(user.isPresent() &&
           user.get().getPassword().equals(request.getPassword())) {

            return user.get();
        }

        throw new RuntimeException("Invalid credentials");
    }
}