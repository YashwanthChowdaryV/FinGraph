package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.LendingResponse;

@Service
public class LendingService {

    public LendingResponse simulate(

            double amount,
            double interestRate,
            int months,
            double trustScore

    ) {

        double yearlyRate = interestRate / 100.0;

        double profit =
                amount *
                yearlyRate *
                (months / 12.0);

        double totalReturn = amount + profit;

        double minRate;
        double maxRate;
        String risk;
        String recommendation;

        // ---------- TRUST BASED SUGGESTION ----------

        if (trustScore >= 750) {

            minRate = 5;
            maxRate = 8;
            risk = "LOW";

            recommendation =
                    "Safe borrower. Use low interest for stable returns.";

        } else if (trustScore >= 600) {

            minRate = 8;
            maxRate = 12;
            risk = "MEDIUM";

            recommendation =
                    "Moderate trust. Keep interest between 8–12%.";

        } else if (trustScore >= 400) {

            minRate = 12;
            maxRate = 18;
            risk = "HIGH";

            recommendation =
                    "Risky borrower. Use higher interest.";

        } else {

            minRate = 18;
            maxRate = 25;
            risk = "VERY HIGH";

            recommendation =
                    "Very risky. Lend only with high interest.";

        }

        return new LendingResponse(

                amount,
                interestRate,
                months,
                profit,
                totalReturn,
                minRate,
                maxRate,
                risk,
                recommendation

        );

    }
}