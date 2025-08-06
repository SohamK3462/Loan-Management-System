package com.hdfc.bank.models;

public class PersonalLoan extends Loan{


    public PersonalLoan(String customerName, double loanAmount, int loanId, String purpose) {
        super(customerName, loanAmount, loanId);
        this.purpose = purpose;
    }

    private String purpose;

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    @Override
    public double calculateEMI() {
        double interest = getLoanAmount()*0.12*2;
        double totalAmount =  getLoanAmount()+interest;
        return totalAmount/24;
    }

    public void printDetails(){
        super.printDetails();
        System.out.print(" | Type: Personal | Purpose: "+purpose+" ");

    }
}
