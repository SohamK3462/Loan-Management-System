package com.hdfc.bank.models;

import com.hdfc.bank.services.Services;

public class HomeLoan extends Loan{
    public HomeLoan(String customerName, double loanAmount, int loanId, String propertyAddress) {
        super(customerName, loanAmount, loanId);
        this.propertyAddress = propertyAddress;
    }

    private String propertyAddress;

    public String getPropertyAddress() {
        return propertyAddress;
    }

    public void setPropertyAddress(String propertyAddress) {
        this.propertyAddress = propertyAddress;
    }

    @Override
    public double calculateEMI() {
        double interest = getLoanAmount()*0.10*2;
        double totalAmount =  getLoanAmount()+interest;
        return totalAmount/24;
    }

    public void printDetails(){
        super.printDetails();
        System.out.print(" | Type: HomeLoan | Property Address: "+propertyAddress+" ");


    }
}
