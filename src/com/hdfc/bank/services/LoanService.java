package com.hdfc.bank.services;

import com.hdfc.bank.models.*;

public class LoanService {
    public void printEMIDetails(Loan loan) {
        System.out.printf("EMI: ₹%.2f\n", loan.calculateEMI());
        if (loan instanceof HomeLoan) {
            HomeLoan hl = (HomeLoan) loan;
            System.out.println("Property Address: " + getPropertyAddress(hl));
        } else if (loan instanceof PersonalLoan) {
            PersonalLoan pl = (PersonalLoan) loan;
            System.out.println("Purpose: " + getPurpose(pl));
        }
    }

    private String getPropertyAddress(HomeLoan homeLoan) {
        try {
            java.lang.reflect.Field f = HomeLoan.class.getDeclaredField("propertyAddress");
            f.setAccessible(true);
            return (String) f.get(homeLoan);
        } catch (Exception e) {
            return "N/A";
        }
    }

    private String getPurpose(PersonalLoan personalLoan) {
        try {
            java.lang.reflect.Field f = PersonalLoan.class.getDeclaredField("purpose");
            f.setAccessible(true);
            return (String) f.get(personalLoan);
        } catch (Exception e) {
            return "N/A";
        }
    }
}
