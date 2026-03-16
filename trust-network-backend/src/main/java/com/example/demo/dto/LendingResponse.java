package com.example.demo.dto;

public class LendingResponse {

    private double amount;
    private double interestRate;
    private int months;

    private double profit;
    private double totalReturn;

    private double suggestedMinRate;
    private double suggestedMaxRate;

    private String riskLevel;
    private String recommendation;

    public LendingResponse(
            double amount,
            double interestRate,
            int months,
            double profit,
            double totalReturn,
            double suggestedMinRate,
            double suggestedMaxRate,
            String riskLevel,
            String recommendation
    ) {
        this.amount = amount;
        this.interestRate = interestRate;
        this.months = months;
        this.profit = profit;
        this.totalReturn = totalReturn;
        this.suggestedMinRate = suggestedMinRate;
        this.suggestedMaxRate = suggestedMaxRate;
        this.riskLevel = riskLevel;
        this.recommendation = recommendation;
    }

    public double getAmount() { return amount; }
    public double getInterestRate() { return interestRate; }
    public int getMonths() { return months; }

    public double getProfit() { return profit; }
    public double getTotalReturn() { return totalReturn; }

    public double getSuggestedMinRate() { return suggestedMinRate; }
    public double getSuggestedMaxRate() { return suggestedMaxRate; }

    public String getRiskLevel() { return riskLevel; }

    public String getRecommendation() { return recommendation; }
}