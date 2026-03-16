package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ================= BASIC =================

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private String role;

    private String status;

    private String phoneNumber;

    private String gender;

    private String dateOfBirth;


    // ================= ADDRESS =================

    private String houseNumber;
    private String street;
    private String city;
    private String state;
    private String country;
    private String pincode;


    // ================= BANK =================

    private String bankAccountNumber;
    private String ifscCode;
    private String bankName;
    private String branchName;

    private String accountType;
    private String customerId;


    // ================= FINANCIAL =================

    private String occupation;
    private String companyName;

    private Double monthlyIncome;
    private Double annualIncome;

    private Double walletBalance;


    // ================= KYC =================

    private String aadhaarNumber;
    private String panNumber;

    private String kycStatus;

    private LocalDateTime kycVerifiedDate;


    // ================= IMAGES =================

    @Lob
    private String profileImage;

    @Lob
    private String idProofImage;

    @Lob
    private String addressProofImage;

    @Lob
    private String panImage;

    @Lob
    private String aadhaarImage;

    @Lob
    private String selfieImage;


    // ================= SECURITY =================

    private LocalDateTime lastLogin;

    private Boolean twoFactorEnabled;


    // ================= SYSTEM =================

    @Column(name = "created_at")
    private LocalDateTime createdAt;



    public User() {
    }


    @PrePersist
    public void prePersist() {

        this.createdAt = LocalDateTime.now();

        if (this.role == null)
            this.role = "USER";

        if (this.status == null)
            this.status = "ACTIVE";

        if (this.walletBalance == null)
            this.walletBalance = 10000.0;

        if (this.kycStatus == null)
            this.kycStatus = "PENDING";

        if (this.twoFactorEnabled == null)
            this.twoFactorEnabled = false;
    }


    // ================= GETTERS / SETTERS =================


    public Long getId() { return id; }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }


    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }


    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }


    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }


    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }


    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }


    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }


    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }


    // ADDRESS

    public String getHouseNumber() { return houseNumber; }
    public void setHouseNumber(String houseNumber) { this.houseNumber = houseNumber; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }


    // BANK

    public String getBankAccountNumber() { return bankAccountNumber; }
    public void setBankAccountNumber(String bankAccountNumber) { this.bankAccountNumber = bankAccountNumber; }

    public String getIfscCode() { return ifscCode; }
    public void setIfscCode(String ifscCode) { this.ifscCode = ifscCode; }

    public String getBankName() { return bankName; }
    public void setBankName(String bankName) { this.bankName = bankName; }

    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }


    // FINANCIAL

    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public Double getMonthlyIncome() { return monthlyIncome; }
    public void setMonthlyIncome(Double monthlyIncome) { this.monthlyIncome = monthlyIncome; }

    public Double getAnnualIncome() { return annualIncome; }
    public void setAnnualIncome(Double annualIncome) { this.annualIncome = annualIncome; }

    public Double getWalletBalance() { return walletBalance; }
    public void setWalletBalance(Double walletBalance) { this.walletBalance = walletBalance; }


    // KYC

    public String getAadhaarNumber() { return aadhaarNumber; }
    public void setAadhaarNumber(String aadhaarNumber) { this.aadhaarNumber = aadhaarNumber; }

    public String getPanNumber() { return panNumber; }
    public void setPanNumber(String panNumber) { this.panNumber = panNumber; }

    public String getKycStatus() { return kycStatus; }
    public void setKycStatus(String kycStatus) { this.kycStatus = kycStatus; }

    public LocalDateTime getKycVerifiedDate() { return kycVerifiedDate; }
    public void setKycVerifiedDate(LocalDateTime kycVerifiedDate) { this.kycVerifiedDate = kycVerifiedDate; }


    // IMAGES

    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

    public String getIdProofImage() { return idProofImage; }
    public void setIdProofImage(String idProofImage) { this.idProofImage = idProofImage; }

    public String getAddressProofImage() { return addressProofImage; }
    public void setAddressProofImage(String addressProofImage) { this.addressProofImage = addressProofImage; }

    public String getPanImage() { return panImage; }
    public void setPanImage(String panImage) { this.panImage = panImage; }

    public String getAadhaarImage() { return aadhaarImage; }
    public void setAadhaarImage(String aadhaarImage) { this.aadhaarImage = aadhaarImage; }

    public String getSelfieImage() { return selfieImage; }
    public void setSelfieImage(String selfieImage) { this.selfieImage = selfieImage; }


    // SECURITY

    public LocalDateTime getLastLogin() { return lastLogin; }
    public void setLastLogin(LocalDateTime lastLogin) { this.lastLogin = lastLogin; }

    public Boolean getTwoFactorEnabled() { return twoFactorEnabled; }
    public void setTwoFactorEnabled(Boolean twoFactorEnabled) { this.twoFactorEnabled = twoFactorEnabled; }


    public LocalDateTime getCreatedAt() { return createdAt; }

}