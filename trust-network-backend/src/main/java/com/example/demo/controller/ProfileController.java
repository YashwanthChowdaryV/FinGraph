package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@RestController
@RequestMapping("/profile")
@CrossOrigin
public class ProfileController {

    @Autowired
    private UserRepository userRepository;


    // ================= GET PROFILE =================

    @GetMapping("/{id}")
    public User getProfile(@PathVariable Long id) {

        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

    }



    // ================= UPDATE PROFILE =================

    @PutMapping("/{id}")
    public User updateProfile(
            @PathVariable Long id,
            @RequestBody User updatedUser
    ) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));


        // ---------- BASIC ----------

        user.setName(updatedUser.getName());
        user.setPhoneNumber(updatedUser.getPhoneNumber());
        user.setGender(updatedUser.getGender());
        user.setDateOfBirth(updatedUser.getDateOfBirth());


        // ---------- ADDRESS ----------

        user.setHouseNumber(updatedUser.getHouseNumber());
        user.setStreet(updatedUser.getStreet());
        user.setCity(updatedUser.getCity());
        user.setState(updatedUser.getState());
        user.setCountry(updatedUser.getCountry());
        user.setPincode(updatedUser.getPincode());


        // ---------- BANK ----------

        user.setBankName(updatedUser.getBankName());
        user.setBankAccountNumber(updatedUser.getBankAccountNumber());
        user.setIfscCode(updatedUser.getIfscCode());
        user.setBranchName(updatedUser.getBranchName());

        user.setAccountType(updatedUser.getAccountType());
        user.setCustomerId(updatedUser.getCustomerId());


        // ---------- FINANCIAL ----------

        user.setOccupation(updatedUser.getOccupation());
        user.setCompanyName(updatedUser.getCompanyName());
        user.setMonthlyIncome(updatedUser.getMonthlyIncome());
        user.setAnnualIncome(updatedUser.getAnnualIncome());


        // ---------- KYC ----------

        user.setAadhaarNumber(updatedUser.getAadhaarNumber());
        user.setPanNumber(updatedUser.getPanNumber());
        user.setKycStatus(updatedUser.getKycStatus());
        user.setKycVerifiedDate(updatedUser.getKycVerifiedDate());


        // ---------- IMAGES ----------

        user.setProfileImage(updatedUser.getProfileImage());
        user.setIdProofImage(updatedUser.getIdProofImage());
        user.setAddressProofImage(updatedUser.getAddressProofImage());

        user.setPanImage(updatedUser.getPanImage());
        user.setAadhaarImage(updatedUser.getAadhaarImage());
        user.setSelfieImage(updatedUser.getSelfieImage());


        // ---------- SECURITY ----------

        user.setLastLogin(updatedUser.getLastLogin());
        user.setTwoFactorEnabled(updatedUser.getTwoFactorEnabled());


        return userRepository.save(user);

    }

}