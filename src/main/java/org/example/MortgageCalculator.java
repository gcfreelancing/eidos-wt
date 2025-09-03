package org.example;

public class MortgageCalculator {
    public static void main(String[] args) {
        // Inputs
        double annualInterestRate = 6.0; // in percent
        int loanTermYears = 15;
        double loanAmount = 100000.0;

        // Convert annual interest rate to monthly and to decimal
        double monthlyInterestRate = (annualInterestRate / 100) / 12;

        // Total number of payments (months)
        int totalPayments = loanTermYears * 12;

        // PMT formula
        double monthlyPayment = (monthlyInterestRate * loanAmount) /
                (1 - Math.pow(1 + monthlyInterestRate, -totalPayments));

        // Output the result
        System.out.printf("Monthly Mortgage Payment: %.2f€%n", monthlyPayment);
    }
}
