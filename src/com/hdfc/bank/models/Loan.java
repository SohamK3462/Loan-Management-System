package com.hdfc.bank.models;

public abstract class Loan {

    public static final String COMPANY_NAME = "HDFC Life";
    private final int loanId;
    private String customerName;
    private double loanAmount;

    public Loan(String customerName, double loanAmount, int loanId) {
        this.customerName = customerName;
        this.loanAmount = loanAmount;
        this.loanId = loanId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public int getLoanId() {
        return loanId;
    }




    @Override
    public String toString() {
        return "Loan{" +
                "customerName='" + customerName + '\'' +
                ", loanId=" + loanId +
                ", loanAmount=" + loanAmount +
                '}';
    }

    public abstract double calculateEMI();


    public void printDetails(){

        System.out.print("Loan Id: "+loanId+" | Customer: "+customerName);
    }
}
