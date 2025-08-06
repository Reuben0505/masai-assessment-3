package com.hdfc.bank.main;

import com.hdfc.bank.models.*;
import com.hdfc.bank.services.LoanService;

public class Main {
    public static void main(String[] args) {
        Loan[] loans = new Loan[] {
                new HomeLoan(20001, "Akshita", 5000000, "Chembur, Mumbai"),
                new PersonalLoan(20002, "Aayushi", 3000000, "Wedding"),
                new HomeLoan(20003, "Reuben", 2500000, "Bandra , Mumbai"),
                new PersonalLoan(20004, "Akshita", 1000000, "Car Loan"),
        };

        LoanService service = new LoanService();

        for (Loan loan : loans) {
            double emi = loan.calculateEMI();
            System.out.printf(
                    "Loan ID: %d | Customer: %s | Type: %s | EMI: %.1f\n",
                    loan.getLoanId(),
                    loan.getCustomerName(),
                    loan.getClass().getSimpleName(),
                    emi
            );
        }
    }
}
