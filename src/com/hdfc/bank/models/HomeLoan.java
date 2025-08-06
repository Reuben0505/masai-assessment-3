package com.hdfc.bank.models;

public class HomeLoan extends Loan {
    private final String propertyAddress;

    public HomeLoan(int loanId, String customerName, double loanAmount, String propertyAddress) {
        super(loanId, customerName, loanAmount);
        this.propertyAddress = propertyAddress;
    }

    @Override
    public double calculateEMI() {
        double principal = getLoanAmount();
        double annualRate = 7.5 / 100;
        int tenureMonths = 240;
        double monthlyRate = annualRate / 12;
        return (principal * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths)) /
                (Math.pow(1 + monthlyRate, tenureMonths) - 1);
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Property Address : " + propertyAddress);
        System.out.printf("EMI              : ₹%.2f\n", calculateEMI());
    }

    public void applyInsurance() {
        System.out.println("Basic home insurance applied.");
    }

    public void applyInsurance(String provider) {
        System.out.println("Home insurance applied with provider: " + provider);
    }

    public void applyInsurance(String provider, double insuredAmount) {
        System.out.println("Home insurance applied with provider: " + provider + ", Amount: ₹" + insuredAmount);
    }
}
