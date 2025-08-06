package com.hdfc.bank.models;

public class PersonalLoan extends Loan {
    private String purpose;

    public PersonalLoan(int loanId, String customerName, double loanAmount, String purpose) {
        super(loanId, customerName, loanAmount);
        this.purpose = purpose;
    }

    @Override
    public double calculateEMI() {
        double principal = getLoanAmount();
        double annualRate = 12.0 / 100;
        int tenureMonths = 60;
        double monthlyRate = annualRate / 12;
        return (principal * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths)) /
                (Math.pow(1 + monthlyRate, tenureMonths) - 1);
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Loan Purpose     : " + purpose);
        System.out.printf("EMI              : ₹%.2f\n", calculateEMI());
    }

    public void applyInsurance() {
        System.out.println("Optional personal loan insurance applied.");
    }

    public void applyInsurance(boolean accidentalCover) {
        if (accidentalCover) {
            System.out.println("Personal loan insurance with accidental cover applied.");
        } else {
            System.out.println("Standard personal loan insurance applied.");
        }
    }

    public void applyInsurance(String provider, double premiumAmount) {
        System.out.println("Insurance applied via " + provider + " with premium ₹" + premiumAmount);
    }
}
